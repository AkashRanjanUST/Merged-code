package com.costco.replatform.foundation.printrouter.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PrinterDiscoveryExceptionTest {

    @Test
    void constructors_createExceptionWithExpectedMessageAndCause() {
        PrinterDiscoveryException emptyEx = new PrinterDiscoveryException();
        assertNull(emptyEx.getMessage());
        assertNull(emptyEx.getCause());

        PrinterDiscoveryException msgEx = new PrinterDiscoveryException("Printer discovery failed");
        assertEquals("Printer discovery failed", msgEx.getMessage());
        assertNull(msgEx.getCause());

        Throwable rootCause = new RuntimeException("LDAP connection error");
        PrinterDiscoveryException causeEx = new PrinterDiscoveryException(rootCause);
        assertSame(rootCause, causeEx.getCause());

        PrinterDiscoveryException msgAndCauseEx =
                new PrinterDiscoveryException("Printer discovery failed", rootCause);
        assertEquals("Printer discovery failed", msgAndCauseEx.getMessage());
        assertSame(rootCause, msgAndCauseEx.getCause());
    }
}
