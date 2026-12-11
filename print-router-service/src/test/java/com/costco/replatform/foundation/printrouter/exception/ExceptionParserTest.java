package com.costco.replatform.foundation.printrouter.exception;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.client.ResourceAccessException;

import javax.naming.AuthenticationException;
import javax.naming.CommunicationException;
import javax.naming.NamingException;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.nio.charset.StandardCharsets;
import java.security.cert.CertificateException;
import java.util.concurrent.TimeoutException;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class ExceptionParserTest {

    @Test
    void constructor_createsInstance() {
        assertNotNull(new ExceptionParser());
    }

    @ParameterizedTest
    @MethodSource("provideThrowableMappings")
    void getHttpStatusAndErrorCode_allBranches(
            Throwable cause,
            HttpStatus expectedStatus,
            ErrorCode expectedErrorCode) {

        assertEquals(expectedStatus, ExceptionParser.getHttpStatus(cause));
        assertEquals(expectedErrorCode, ExceptionParser.getErrorCode(cause));
    }

    private static Stream<Arguments> provideThrowableMappings() {
        HttpClientErrorException badRequestEx = HttpClientErrorException.create(
                HttpStatus.BAD_REQUEST, "Bad Request", HttpHeaders.EMPTY, new byte[0], StandardCharsets.UTF_8);
        HttpClientErrorException notFoundEx = HttpClientErrorException.create(
                HttpStatus.NOT_FOUND, "Not Found", HttpHeaders.EMPTY, new byte[0], StandardCharsets.UTF_8);
        HttpClientErrorException unauthorizedEx = HttpClientErrorException.create(
                HttpStatus.UNAUTHORIZED, "Unauthorized", HttpHeaders.EMPTY, new byte[0], StandardCharsets.UTF_8);
        HttpServerErrorException serverErrorEx = HttpServerErrorException.create(
                HttpStatus.INTERNAL_SERVER_ERROR, "Server Error", HttpHeaders.EMPTY, new byte[0], StandardCharsets.UTF_8);

        return Stream.of(
                // Null cause
                Arguments.of(null, HttpStatus.INTERNAL_SERVER_ERROR, ErrorCode.INTERNAL_SERVER_ERROR),

                // 400 - Client Errors
                Arguments.of(new IllegalArgumentException("bad arg"), HttpStatus.BAD_REQUEST, ErrorCode.ILLEGAL_ARGUMENT),
                Arguments.of(new NumberFormatException("nan"), HttpStatus.BAD_REQUEST, ErrorCode.ILLEGAL_ARGUMENT),

                // 401 - Authentication
                Arguments.of(new AuthenticationException("auth failed"), HttpStatus.UNAUTHORIZED, ErrorCode.LDAP_AUTHENTICATION_FAILED),

                // 403 - Authorization
                Arguments.of(new SecurityException("forbidden"), HttpStatus.FORBIDDEN, ErrorCode.INTERNAL_SERVER_ERROR),

                // 502 - SSL / Certificate
                Arguments.of(new SSLHandshakeException("handshake"), HttpStatus.BAD_GATEWAY, ErrorCode.SSL_HANDSHAKE_FAILED),
                Arguments.of(new SSLException("ssl"), HttpStatus.BAD_GATEWAY, ErrorCode.SSL_HANDSHAKE_FAILED),
                Arguments.of(new CertificateException("cert"), HttpStatus.BAD_GATEWAY, ErrorCode.CERTIFICATE_VALIDATION_FAILED),

                // 503 - Service Unavailable / LDAP
                Arguments.of(new ConnectException("connect"), HttpStatus.SERVICE_UNAVAILABLE, ErrorCode.PRINTER_UNREACHABLE),
                Arguments.of(new SocketException("socket"), HttpStatus.SERVICE_UNAVAILABLE, ErrorCode.SERVICE_UNAVAILABLE),
                Arguments.of(new CommunicationException("comm"), HttpStatus.SERVICE_UNAVAILABLE, ErrorCode.LDAP_CONNECTION_FAILED),
                Arguments.of(new NamingException("naming"), HttpStatus.SERVICE_UNAVAILABLE, ErrorCode.LDAP_CONNECTION_FAILED),

                // 504 - Timeout
                Arguments.of(new SocketTimeoutException("socket timeout"), HttpStatus.GATEWAY_TIMEOUT, ErrorCode.CONNECTION_TIMEOUT),
                Arguments.of(new TimeoutException("timeout"), HttpStatus.GATEWAY_TIMEOUT, ErrorCode.INTERNAL_SERVER_ERROR),

                // REST Client Errors
                Arguments.of(badRequestEx, HttpStatus.BAD_REQUEST, ErrorCode.INVALID_REQUEST),
                Arguments.of(notFoundEx, HttpStatus.NOT_FOUND, ErrorCode.INVALID_REQUEST),
                Arguments.of(unauthorizedEx, HttpStatus.UNAUTHORIZED, ErrorCode.INVALID_REQUEST),
                Arguments.of(serverErrorEx, HttpStatus.BAD_GATEWAY, ErrorCode.DOWNSTREAM_SERVICE_FAILURE),
                Arguments.of(new ResourceAccessException("resource"), HttpStatus.SERVICE_UNAVAILABLE, ErrorCode.SERVICE_UNAVAILABLE),

                // JSON Processing
                Arguments.of(new JsonParseException(null, "parse error"), HttpStatus.BAD_REQUEST, ErrorCode.INVALID_INPUT_FORMAT),
                Arguments.of(new JsonMappingException(null, "mapping error"), HttpStatus.BAD_REQUEST, ErrorCode.INVALID_INPUT_FORMAT),

                // Unsupported Operation & Fallback
                Arguments.of(new UnsupportedOperationException("unsupported"), HttpStatus.NOT_IMPLEMENTED, ErrorCode.INTERNAL_SERVER_ERROR),
                Arguments.of(new RuntimeException("generic fallback"), HttpStatus.INTERNAL_SERVER_ERROR, ErrorCode.INTERNAL_SERVER_ERROR)
        );
    }
}
