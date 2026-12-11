package com.costco.replatform.foundation.printrouter.common.enums;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static org.junit.jupiter.api.Assertions.*;

class PrinterTypeTest {

    @Test
    void values_returnsAllPrinterTypes() {
        PrinterType[] values = PrinterType.values();
        assertEquals(2, values.length);
        assertArrayEquals(new PrinterType[]{
                PrinterType.ZEBRA,
                PrinterType.LASER
        }, values);
    }

    @ParameterizedTest
    @EnumSource(PrinterType.class)
    void valueOf_validName_returnsMatchingEnum(PrinterType printerType) {
        assertEquals(printerType, PrinterType.valueOf(printerType.name()));
    }

    @Test
    void valueOf_invalidName_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> PrinterType.valueOf("INVALID_PRINTER"));
    }
}
