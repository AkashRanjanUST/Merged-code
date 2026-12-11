package com.costco.replatform.foundation.printrouter.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PrintRouteResponseInvalidExceptionTest {

    @Test
    void constructors_createExceptionWithExpectedMessageAndCause() {
        PrintRouteResponseInvalidException emptyEx = new PrintRouteResponseInvalidException();
        assertNull(emptyEx.getMessage());
        assertNull(emptyEx.getCause());

        PrintRouteResponseInvalidException msgEx = new PrintRouteResponseInvalidException("Invalid print route response");
        assertEquals("Invalid print route response", msgEx.getMessage());
        assertNull(msgEx.getCause());

        Throwable rootCause = new RuntimeException("Malformed IPP response");
        PrintRouteResponseInvalidException causeEx = new PrintRouteResponseInvalidException(rootCause);
        assertSame(rootCause, causeEx.getCause());

        PrintRouteResponseInvalidException msgAndCauseEx =
                new PrintRouteResponseInvalidException("Invalid print route response", rootCause);
        assertEquals("Invalid print route response", msgAndCauseEx.getMessage());
        assertSame(rootCause, msgAndCauseEx.getCause());
    }
}
