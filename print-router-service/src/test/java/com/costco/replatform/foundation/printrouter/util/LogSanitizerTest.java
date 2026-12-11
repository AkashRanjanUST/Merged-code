package com.costco.replatform.foundation.printrouter.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class LogSanitizerTest {

    @Test
    void sanitize_regularText() {

        assertEquals(
                "hello",
                LogSanitizer.sanitize("hello"));
    }

    @Test
    void sanitize_controlCharacters() {

        assertEquals(
                "a\\u000ab",
                LogSanitizer.sanitize("a\nb"));
    }

    @Test
    void sanitize_nullValue() {

        assertEquals(
                "null",
                LogSanitizer.sanitize(null));
    }

    @Test
    void mask_nullValue() {

        assertEquals(
                "****",
                LogSanitizer.mask(null));
    }

    @Test
    void mask_emptyValue() {

        assertEquals(
                "****",
                LogSanitizer.mask(""));
    }

    @Test
    void mask_shortValue() {

        assertEquals(
                "***",
                LogSanitizer.mask("abc"));
    }

    @Test
    void mask_exactlyFourCharacters() {

        assertEquals(
                "****",
                LogSanitizer.mask("abcd"));
    }

    @Test
    void mask_longValue() {

        assertEquals(
                "****ef",
                LogSanitizer.mask("abcdef"));
    }
}