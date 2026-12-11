package com.costco.replatform.foundation.printrouter.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.springframework.http.HttpStatus;

import javax.net.ssl.SSLHandshakeException;
import java.net.ConnectException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class PrintStatusCheckExceptionTest {

    @Test
    void constructors_createExceptionWithExpectedMessageAndCause() {
        PrintStatusCheckException emptyEx = new PrintStatusCheckException();
        assertNull(emptyEx.getMessage());
        assertNull(emptyEx.getCause());

        PrintStatusCheckException msgEx = new PrintStatusCheckException("Status check failed");
        assertEquals("Status check failed", msgEx.getMessage());
        assertNull(msgEx.getCause());

        Throwable rootCause = new RuntimeException("IO failure");
        PrintStatusCheckException causeEx = new PrintStatusCheckException(rootCause);
        assertSame(rootCause, causeEx.getCause());

        PrintStatusCheckException msgAndCauseEx = new PrintStatusCheckException("Status check failed", rootCause);
        assertEquals("Status check failed", msgAndCauseEx.getMessage());
        assertSame(rootCause, msgAndCauseEx.getCause());
    }

    @ParameterizedTest
    @MethodSource("provideStatusCheckCauses")
    void getHttpStatus_allBranches(Throwable cause, HttpStatus expectedStatus) {
        assertEquals(expectedStatus, PrintStatusCheckException.getHttpStatus(cause));
    }

    private static Stream<Arguments> provideStatusCheckCauses() {
        return Stream.of(
                Arguments.of(new SocketTimeoutException("Timeout"), HttpStatus.GATEWAY_TIMEOUT),
                Arguments.of(new ConnectException("Connection refused"), HttpStatus.SERVICE_UNAVAILABLE),
                Arguments.of(new SocketException("Socket closed"), HttpStatus.SERVICE_UNAVAILABLE),
                Arguments.of(new SSLHandshakeException("SSL error"), HttpStatus.BAD_GATEWAY),
                Arguments.of(new IllegalArgumentException("Bad arg"), HttpStatus.BAD_REQUEST),
                Arguments.of(new RuntimeException("Generic error"), HttpStatus.INTERNAL_SERVER_ERROR),
                Arguments.of(null, HttpStatus.INTERNAL_SERVER_ERROR)
        );
    }
}
