package com.costco.replatform.foundation.printrouter.util;

import com.costco.replatform.foundation.printrouter.model.PrinterIppResponse;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;

import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;

class ResponseHandlerTest {

    private final ResponseHandler responseHandler =
            new ResponseHandler();

    @Test
    void buildServiceErrorResponse_nullResponse_returnsInternalServerError() {

        PrinterIppResponse response =
                responseHandler.buildServiceErrorResponse(
                        "TXN001",
                        null);

        assertNotNull(response);
        assertFalse(response.isOk());

        assertEquals(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                response.getStatus());

        assertEquals(
                "Internal server error while processing vendor creation",
                response.getMessage());
    }

    @Test
    void buildServiceErrorResponse_validResponse_returnsServiceValues() {

        PrinterIppResponse serviceResponse =
                new PrinterIppResponse();

        serviceResponse.setStatus(400);
        serviceResponse.setMessage("Bad Request");

        PrinterIppResponse response =
                responseHandler.buildServiceErrorResponse(
                        "TXN002",
                        serviceResponse);

        assertFalse(response.isOk());

        assertEquals(
                400,
                response.getStatus());

        assertEquals(
                "Bad Request",
                response.getMessage());
    }

    @Test
    void buildServiceErrorResponse_nullMessage_usesDefaultMessage() {

        PrinterIppResponse serviceResponse =
                new PrinterIppResponse();

        serviceResponse.setStatus(404);
        serviceResponse.setMessage(null);

        PrinterIppResponse response =
                responseHandler.buildServiceErrorResponse(
                        "TXN003",
                        serviceResponse);

        assertFalse(response.isOk());

        assertEquals(
                404,
                response.getStatus());

        assertEquals(
                "Service error occurred during vendor creation",
                response.getMessage());
    }

    @Test
    void buildServiceErrorResponse_zeroStatus_returnsInternalServerError() {

        PrinterIppResponse serviceResponse =
                new PrinterIppResponse();

        serviceResponse.setStatus(0);
        serviceResponse.setMessage("Failure");

        PrinterIppResponse response =
                responseHandler.buildServiceErrorResponse(
                        "TXN004",
                        serviceResponse);

        assertEquals(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                response.getStatus());

        assertEquals(
                "Failure",
                response.getMessage());
    }

    @Test
    void resolveHttpStatus_positiveStatus_returnsSameStatus() {

        assertEquals(
                200,
                responseHandler.resolveHttpStatus(200));
    }

    @Test
    void resolveHttpStatus_zero_returnsInternalServerError() {

        assertEquals(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                responseHandler.resolveHttpStatus(0));
    }

    @Test
    void resolveHttpStatus_negative_returnsInternalServerError() {

        assertEquals(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                responseHandler.resolveHttpStatus(-1));
    }

    @Test
    void buildErrorResponse_populatesResponseFields() {

        PrinterIppResponse response =
                responseHandler.buildErrorResponse(
                        "TXN005",
                        500,
                        "Some Error");

        assertNotNull(response);

        assertFalse(response.isOk());

        assertEquals(
                500,
                response.getStatus());

        assertEquals(
                "Some Error",
                response.getMessage());
    }

    @Test
    void buildSuccessResponse_populatesResponseFields()
            throws Exception {

        Method method =
                ResponseHandler.class.getDeclaredMethod(
                        "buildSuccessResponse",
                        String.class,
                        int.class,
                        String.class);

        method.setAccessible(true);

        PrinterIppResponse response =
                (PrinterIppResponse) method.invoke(
                        responseHandler,
                        "TXN006",
                        200,
                        "Success");

        assertNotNull(response);

        assertTrue(response.isOk());

        assertEquals(
                200,
                response.getStatus());

        assertEquals(
                "Success",
                response.getMessage());
    }
}