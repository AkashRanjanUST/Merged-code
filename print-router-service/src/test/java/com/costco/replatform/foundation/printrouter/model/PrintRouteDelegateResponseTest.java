package com.costco.replatform.foundation.printrouter.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PrintRouteDelegateResponseTest {

    @Test
    void gettersAndSetters_coverAllFields() {
        PrintRouteDelegateResponse response = new PrintRouteDelegateResponse();

        response.setMessage("Print route delegated successfully");
        response.setStatus("SUCCESS");
        response.setUrl("https://10.0.0");
        response.setHttpStatus(200);
        response.setErrorType("NONE");

        assertEquals("Print route delegated successfully", response.getMessage());
        assertEquals("SUCCESS", response.getStatus());
        assertEquals("https://10.0.0", response.getUrl());
        assertEquals(200, response.getHttpStatus());
        assertEquals("NONE", response.getErrorType());
    }
}
