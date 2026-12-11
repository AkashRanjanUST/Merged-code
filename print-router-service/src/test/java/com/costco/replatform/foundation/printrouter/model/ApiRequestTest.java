package com.costco.replatform.foundation.printrouter.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ApiRequestTest {

    @Test
    void gettersAndSetters_coverAllFields() {
        ApiRequest<String> apiRequest = new ApiRequest<>();

        apiRequest.setRequest("TEST_PAYLOAD");
        apiRequest.setRequestId("REQ-12345");
        apiRequest.setSource("PRINT_CLIENT");
        apiRequest.setTimestamp("2026-12-11T12:00:00Z");

        assertEquals("TEST_PAYLOAD", apiRequest.getRequest());
        assertEquals("REQ-12345", apiRequest.getRequestId());
        assertEquals("PRINT_CLIENT", apiRequest.getSource());
        assertEquals("2026-12-11T12:00:00Z", apiRequest.getTimestamp());
    }
}
