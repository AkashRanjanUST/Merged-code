package com.costco.replatform.foundation.printrouter.common.enums;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static org.junit.jupiter.api.Assertions.*;

class PrintDiscoveryStatusTest {

    @Test
    void values_returnsAllFiveStatuses() {
        PrintDiscoveryStatus[] values = PrintDiscoveryStatus.values();
        assertEquals(5, values.length);
        assertArrayEquals(new PrintDiscoveryStatus[]{
                PrintDiscoveryStatus.SUCCESS,
                PrintDiscoveryStatus.FAILED,
                PrintDiscoveryStatus.NOT_FOUND,
                PrintDiscoveryStatus.CONNECTION_ERROR,
                PrintDiscoveryStatus.AUTHENTICATION_FAILED
        }, values);
    }

    @ParameterizedTest
    @EnumSource(PrintDiscoveryStatus.class)
    void valueOf_validName_returnsMatchingEnum(PrintDiscoveryStatus status) {
        assertEquals(status, PrintDiscoveryStatus.valueOf(status.name()));
    }

    @Test
    void valueOf_invalidName_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> PrintDiscoveryStatus.valueOf("INVALID_STATUS"));
    }
}
