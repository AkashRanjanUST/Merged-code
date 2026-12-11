package com.costco.replatform.foundation.printrouter.common.enums;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static org.junit.jupiter.api.Assertions.*;

class PrintRequestStatusTest {

    @Test
    void values_returnsAllFiveStatuses() {
        PrintRequestStatus[] values = PrintRequestStatus.values();
        assertEquals(5, values.length);
        assertArrayEquals(new PrintRequestStatus[]{
                PrintRequestStatus.PRINT_REQUESTED,
                PrintRequestStatus.PRINT_REQUEST_FAILED,
                PrintRequestStatus.PRINTER_NOT_FOUND,
                PrintRequestStatus.PRINTER_CONNECTION_ERROR,
                PrintRequestStatus.PRINTER_AUTHENTICATION_FAILED
        }, values);
    }

    @ParameterizedTest
    @EnumSource(PrintRequestStatus.class)
    void valueOf_validName_returnsMatchingEnum(PrintRequestStatus status) {
        assertEquals(status, PrintRequestStatus.valueOf(status.name()));
    }

    @Test
    void valueOf_invalidName_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> PrintRequestStatus.valueOf("INVALID_STATUS"));
    }
}
