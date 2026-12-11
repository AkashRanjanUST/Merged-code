package com.costco.replatform.foundation.printrouter.util;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;
import java.lang.reflect.Constructor;

class SecurityUtilTest {

    @Test
    void decodeBase64_nullValue() {

        assertNull(
                SecurityUtil.decodeBase64(null));
    }

    @Test
    void decodeBase64_blankValue() {

        assertEquals(
                "   ",
                SecurityUtil.decodeBase64("   "));
    }

    @Test
    void constructorCoverage() throws Exception {

        Constructor<SecurityUtil> constructor =
                SecurityUtil.class.getDeclaredConstructor();

        constructor.setAccessible(true);

        Object instance = constructor.newInstance();

        assertNotNull(instance);
    }

    @Test
    void decodeBase64_validValue() {

        String encoded = "aGVsbG8=";

        assertEquals(
                "hello",
                SecurityUtil.decodeBase64(encoded));
    }

    @Test
    void decodeBase64_invalidBase64_returnsOriginalValue() {

        String invalid = "NotBase64###";

        assertEquals(
                invalid,
                SecurityUtil.decodeBase64(invalid));
    }
}