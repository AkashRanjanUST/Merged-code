package com.costco.replatform.foundation.printrouter.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ApiResponseTest {

    @Test
    void factoryMethods_okWithMessageAndError_setExpectedFields() {
        ApiResponse<String> okWithMsg = ApiResponse.ok("PAYLOAD", "Custom success message");
        assertTrue(okWithMsg.isSuccess());
        assertEquals("PAYLOAD", okWithMsg.getResponse());
        assertEquals("Custom success message", okWithMsg.getMessage());
        assertNull(okWithMsg.getErrorCode());
        assertNull(okWithMsg.getErrorStatus());

        ApiResponse<Object> errorResp = ApiResponse.error("Operation failed");
        assertFalse(errorResp.isSuccess());
        assertNull(errorResp.getResponse());
        assertEquals("Operation failed", errorResp.getMessage());
    }

    @Test
    void settersAndGetters_coverRemainingMethodsAndToString() {
        ApiResponse<String> response = ApiResponse.init("INITIAL");

        response.setSuccess(false);
        response.setResponse("UPDATED");
        response.setErrorCode("PRT_400");
        response.setErrorStatus("400");
        response.setMessage("Bad Request");

        assertFalse(response.isSuccess());
        assertEquals("UPDATED", response.getResponse());
        assertEquals("PRT_400", response.getErrorCode());
        assertEquals("400", response.getErrorStatus());
        assertEquals("Bad Request", response.getMessage());
        assertTrue(response.toString().contains("PRT_400"));
    }
}
