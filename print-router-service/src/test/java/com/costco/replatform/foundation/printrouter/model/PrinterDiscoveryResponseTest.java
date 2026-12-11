package com.costco.replatform.foundation.printrouter.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PrinterDiscoveryResponseTest {

    @Test
    void gettersAndSetters_coverAllFields() {
        PrinterDiscoveryResponse response = new PrinterDiscoveryResponse();

        response.setMessage("Printer discovered successfully");
        response.setStatus("SUCCESS");
        response.setUrl("https://10.0.0");
        response.setHttpStatus(200);
        response.setErrorType("NONE");

        assertEquals("Printer discovered successfully", response.getMessage());
        assertEquals("SUCCESS", response.getStatus());
        assertEquals("https://10.0.0", response.getUrl());
        assertEquals(200, response.getHttpStatus());
        assertEquals("NONE", response.getErrorType());
    }
}
