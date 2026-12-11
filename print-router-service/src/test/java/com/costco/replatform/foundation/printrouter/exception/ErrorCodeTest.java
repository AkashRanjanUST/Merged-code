package com.costco.replatform.foundation.printrouter.exception;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

import static org.junit.jupiter.api.Assertions.*;

class ErrorCodeTest {

    @Test
    void values_returnsAllThirtyThreeErrorCodes() {
        ErrorCode[] values = ErrorCode.values();
        assertEquals(33, values.length);
        assertEquals("PRT_001", ErrorCode.INVALID_REQUEST.getCode());
        assertEquals("The request is invalid.", ErrorCode.INVALID_REQUEST.getDescription());
        assertEquals("PRT_999", ErrorCode.INTERNAL_SERVER_ERROR.getCode());
        assertEquals("Unexpected internal server error.", ErrorCode.INTERNAL_SERVER_ERROR.getDescription());
    }

    @ParameterizedTest
    @EnumSource(ErrorCode.class)
    void getCodeAndDescription_allConstants_returnNonBlankValues(ErrorCode errorCode) {
        assertEquals(errorCode, ErrorCode.valueOf(errorCode.name()));
        assertNotNull(errorCode.getCode());
        assertFalse(errorCode.getCode().isBlank());
        assertNotNull(errorCode.getDescription());
        assertFalse(errorCode.getDescription().isBlank());
    }

    @Test
    void valueOf_invalidName_throwsIllegalArgumentException() {
        assertThrows(IllegalArgumentException.class, () -> ErrorCode.valueOf("NON_EXISTENT_ERROR"));
    }
}
