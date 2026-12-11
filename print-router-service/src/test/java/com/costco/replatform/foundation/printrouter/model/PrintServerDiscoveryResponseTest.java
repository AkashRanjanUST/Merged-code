package com.costco.replatform.foundation.printrouter.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PrintServerDiscoveryResponseTest {

    @Test
    void gettersAndSetters_coverAllFields() {
        PrintServerDiscoveryResponse response = new PrintServerDiscoveryResponse();

        response.setMessage("Printer server discovered");
        response.setStatus("SUCCESS");
        response.setUrl("https://10.0.0");
        response.setHttpStatus(200);
        response.setErrorType("NONE");

        assertEquals("Printer server discovered", response.getMessage());
        assertEquals("SUCCESS", response.getStatus());
        assertEquals("https://10.0.0", response.getUrl());
        assertEquals(200, response.getHttpStatus());
        assertEquals("NONE", response.getErrorType());
    }
}
