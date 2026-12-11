package com.costco.replatform.foundation.printrouter.common.enums;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static org.junit.jupiter.api.Assertions.*;

class PrintTypeTest {

    @Test
    void values_returnsAllSevenPrintTypes() {
        PrintType[] values = PrintType.values();
        assertEquals(7, values.length);
        assertArrayEquals(new PrintType[]{
                PrintType.TABLE,
                PrintType.RTLABEL,
                PrintType.MANIFEST,
                PrintType.SHIPPING_LABEL,
                PrintType.SHIPPING_DOC,
                PrintType.BILL_OF_LANDING,
                PrintType.HANDLING_INSTRUCTION
        }, values);
    }

    @ParameterizedTest
    @EnumSource(PrintType.class)
    void valueOf_validName_returnsMatchingEnum(PrintType printType) {
        assertEquals(printType, PrintType.valueOf(printType.name()));
    }

    @Test
    void valueOf_invalidName_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> PrintType.valueOf("INVALID_TYPE"));
    }
}
