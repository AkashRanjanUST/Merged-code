package com.costco.replatform.foundation.printrouter.exception;

import com.costco.replatform.foundation.printrouter.model.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.MessageSource;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.net.SocketTimeoutException;
import java.util.Locale;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class GlobalExceptionHandlerTest {

    @Mock
    private MessageSource messageSource;

    @InjectMocks
    private GlobalExceptionHandler handler;

    @BeforeEach
    void setUp() {
        lenient().when(messageSource.getMessage(anyString(), any(), any(Locale.class)))
                .thenReturn("Resolved error message");
    }

    @Test
    void handlIllegalArgValidxceptions_returnsBadRequest() {
        IllegalArgumentException ex = new IllegalArgumentException("Invalid IP");

        ResponseEntity<ApiResponse<Void>> response = handler.handlIllegalArgValidxceptions(ex);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(ErrorCode.ILLEGAL_ARGUMENT.getCode(), response.getBody().getErrorCode());
        assertEquals("Resolved error message", response.getBody().getMessage());
    }

    @Test
    void handlePrintRoutetException_returnsParsedHttpStatusAndMessage() {
        PrintRouteException ex = new PrintRouteException("Print send failed", new SocketTimeoutException("Read timed out"));

        ResponseEntity<ApiResponse<Void>> response = handler.handlePrintRoutetException(ex);

        assertNotNull(response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Resolved error message::Print send failed", response.getBody().getMessage());
    }

    @Test
    void handlePrintStatusCheckException_returnsParsedHttpStatus() {
        PrintStatusCheckException ex = new PrintStatusCheckException("Status check failed", new RuntimeException("IO error"));

        ResponseEntity<ApiResponse<Void>> response = handler.handlePrintStatusCheckException(ex);

        assertNotNull(response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Resolved error message", response.getBody().getMessage());
    }

    @Test
    void handlePrintStatusCheckRespInvalidException_returnsUnprocessableContent() {
        PrintStatusCheckInvalidResponseException ex =
                new PrintStatusCheckInvalidResponseException("Invalid status response", new RuntimeException("Bad IPP"));

        ResponseEntity<ApiResponse<Void>> response = handler.handlePrintStatusCheckRespInvalidException(ex);

        assertEquals(HttpStatus.UNPROCESSABLE_CONTENT, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Resolved error message", response.getBody().getMessage());
    }

    @Test
    void handlePrintRouteResponseInvalidException_returnsUnprocessableContent() {
        PrintRouteResponseInvalidException ex =
                new PrintRouteResponseInvalidException("Invalid print response", new RuntimeException("Bad IPP"));

        ResponseEntity<ApiResponse<Void>> response = handler.handlePrintRouteResponseInvalidException(ex);

        assertEquals(HttpStatus.UNPROCESSABLE_CONTENT, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Resolved error message", response.getBody().getMessage());
    }

    @Test
    void handlePrintRouteInvalidArgumentException_returnsBadRequest() {
        PrintRouteInvalidArgumentException ex =
                new PrintRouteInvalidArgumentException("Invalid print argument", new IllegalArgumentException("Empty IP"));

        ResponseEntity<ApiResponse<Void>> response = handler.handlePrintRouteInvalidArgumentException(ex);

        assertEquals(HttpStatus.BAD_REQUEST, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Resolved error message", response.getBody().getMessage());
    }

    @Test
    void handlePrinterDiscoveryException_returnsParsedHttpStatus() {
        PrinterDiscoveryException ex =
                new PrinterDiscoveryException("Discovery failed", new RuntimeException("LDAP error"));

        ResponseEntity<ApiResponse<Void>> response = handler.handlePrinterDiscoveryException(ex);

        assertNotNull(response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals("Resolved error message", response.getBody().getMessage());
    }

    @Test
    void handleUnhandledException_withValidRequest_returnsInternalServerError() {
        HttpServletRequest request = mock(HttpServletRequest.class);
        when(request.getMethod()).thenReturn("POST");
        when(request.getRequestURI()).thenReturn("/api/v1/printroute/send");

        ResponseEntity<ApiResponse<Void>> response =
                handler.handleUnhandledException(new RuntimeException("Unexpected crash"), request);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(ErrorCode.INTERNAL_SERVER_ERROR.getCode(), response.getBody().getErrorCode());
        assertEquals("Resolved error message", response.getBody().getMessage());
    }

    @Test
    void handleUnhandledException_withNullRequest_coversNullBranchInGetRequestInfo() {
        ResponseEntity<ApiResponse<Void>> response =
                handler.handleUnhandledException(new RuntimeException("Unexpected crash"), null);

        assertEquals(HttpStatus.INTERNAL_SERVER_ERROR, response.getStatusCode());
        assertNotNull(response.getBody());
        assertEquals(ErrorCode.INTERNAL_SERVER_ERROR.getCode(), response.getBody().getErrorCode());
    }
}
