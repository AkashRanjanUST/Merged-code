package com.costco.replatform.foundation.printrouter.exception.security;

import com.costco.replatform.foundation.printrouter.security.JasyptEncryptor;
import org.junit.jupiter.api.Test;
import org.springframework.test.util.ReflectionTestUtils;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;

import static org.junit.jupiter.api.Assertions.*;

class JasyptEncryptorTest {

    private JasyptEncryptor createEncryptor()
            throws Exception {

        Constructor<JasyptEncryptor> constructor =
                JasyptEncryptor.class.getDeclaredConstructor();

        constructor.setAccessible(true);

        JasyptEncryptor encryptor =
                constructor.newInstance();

        ReflectionTestUtils.setField(
                encryptor,
                "masterKey",
                "test-master-key");

        return encryptor;
    }

    @Test
    void encryptAndDecrypt_roundTrip()
            throws Exception {

        JasyptEncryptor encryptor =
                createEncryptor();

        String encrypted =
                encryptor.encrypt("hello");

        assertNotNull(encrypted);

        assertNotEquals(
                "hello",
                encrypted);

        String decrypted =
                encryptor.decrypt(encrypted);

        assertEquals(
                "hello",
                decrypted);
    }

    @Test
    void encrypt_nullValue_throwsException()
            throws Exception {

        JasyptEncryptor encryptor =
                createEncryptor();

        IllegalArgumentException exception =
                assertThrows(
                        IllegalArgumentException.class,
                        () -> encryptor.encrypt(null));

        assertEquals(
                "Plain text cannot be null or empty",
                exception.getMessage());
    }

    @Test
    void encrypt_blankValue_throwsException()
            throws Exception {

        JasyptEncryptor encryptor =
                createEncryptor();

        IllegalArgumentException exception =
                assertThrows(
                        IllegalArgumentException.class,
                        () -> encryptor.encrypt("   "));

        assertEquals(
                "Plain text cannot be null or empty",
                exception.getMessage());
    }

    @Test
    void decrypt_nullValue_throwsException()
            throws Exception {

        JasyptEncryptor encryptor =
                createEncryptor();

        IllegalArgumentException exception =
                assertThrows(
                        IllegalArgumentException.class,
                        () -> encryptor.decrypt(null));

        assertEquals(
                "Encrypted text cannot be null or empty",
                exception.getMessage());
    }

    @Test
    void decrypt_blankValue_throwsException()
            throws Exception {

        JasyptEncryptor encryptor =
                createEncryptor();

        IllegalArgumentException exception =
                assertThrows(
                        IllegalArgumentException.class,
                        () -> encryptor.decrypt(" "));

        assertEquals(
                "Encrypted text cannot be null or empty",
                exception.getMessage());
    }

    @Test
    void getEncryptor_emptyMasterKey_throwsException()
            throws Exception {

        JasyptEncryptor encryptor =
                createEncryptor();

        Method method =
                JasyptEncryptor.class
                        .getDeclaredMethod(
                                "getEncryptor",
                                String.class);

        method.setAccessible(true);

        Exception exception =
                assertThrows(
                        Exception.class,
                        () -> method.invoke(
                                encryptor,
                                ""));

        assertTrue(
                exception.getCause()
                        instanceof IllegalArgumentException);

        assertEquals(
                "Master password cannot be null or empty",
                exception.getCause().getMessage());
    }

    @Test
    void getEncryptor_validMasterKey_returnsEncryptor()
            throws Exception {

        JasyptEncryptor encryptor =
                createEncryptor();

        Method method =
                JasyptEncryptor.class
                        .getDeclaredMethod(
                                "getEncryptor",
                                String.class);

        method.setAccessible(true);

        Object result =
                method.invoke(
                        encryptor,
                        "test-master-key");

        assertNotNull(result);
    }
}