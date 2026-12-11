package com.costco.replatform.foundation.printrouter.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PrintRouteInvalidArgumentExceptionTest {

    @Test
    void constructors_createExceptionWithExpectedMessageAndCause() {
        PrintRouteInvalidArgumentException emptyEx = new PrintRouteInvalidArgumentException();
        assertNull(emptyEx.getMessage());
        assertNull(emptyEx.getCause());

        PrintRouteInvalidArgumentException msgEx = new PrintRouteInvalidArgumentException("Invalid print route argument");
        assertEquals("Invalid print route argument", msgEx.getMessage());
        assertNull(msgEx.getCause());

        Throwable rootCause = new IllegalArgumentException("Empty IP");
        PrintRouteInvalidArgumentException causeEx = new PrintRouteInvalidArgumentException(rootCause);
        assertSame(rootCause, causeEx.getCause());

        PrintRouteInvalidArgumentException msgAndCauseEx =
                new PrintRouteInvalidArgumentException("Invalid print route argument", rootCause);
        assertEquals("Invalid print route argument", msgAndCauseEx.getMessage());
        assertSame(rootCause, msgAndCauseEx.getCause());
    }
}
