package com.costco.replatform.foundation.printrouter.security;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;
import org.springframework.test.util.ReflectionTestUtils;

import java.lang.reflect.Constructor;

import static org.junit.jupiter.api.Assertions.*;

class JasyptEncryptorTest {

    private JasyptEncryptor jasyptEncryptor;

    @BeforeEach
    void setUp() throws Exception {
        Constructor<JasyptEncryptor> constructor = JasyptEncryptor.class.getDeclaredConstructor();
        constructor.setAccessible(true);
        jasyptEncryptor = constructor.newInstance();
        ReflectionTestUtils.setField(jasyptEncryptor, "masterKey", "test-master-secret");
    }

    @Test
    void encryptAndDecrypt_validInputs_returnsOriginalText() {
        String plainText = "SensitivePrinterPassword123!";

        String encrypted = jasyptEncryptor.encrypt(plainText);
        assertNotNull(encrypted);
        assertNotEquals(plainText, encrypted);

        String decrypted = jasyptEncryptor.decrypt(encrypted);
        assertEquals(plainText, decrypted);
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "\t\n"})
    void encrypt_nullOrBlankPlainText_throwsIllegalArgumentException(String invalidInput) {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> jasyptEncryptor.encrypt(invalidInput)
        );
        assertEquals("Plain text cannot be null or empty", exception.getMessage());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   ", "\t\n"})
    void decrypt_nullOrBlankEncryptedText_throwsIllegalArgumentException(String invalidInput) {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> jasyptEncryptor.decrypt(invalidInput)
        );
        assertEquals("Encrypted text cannot be null or empty", exception.getMessage());
    }

    @ParameterizedTest
    @NullAndEmptySource
    @ValueSource(strings = {"   "})
    void encrypt_nullOrBlankMasterKey_throwsIllegalArgumentException(String invalidMasterKey) {
        ReflectionTestUtils.setField(jasyptEncryptor, "masterKey", invalidMasterKey);

        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> jasyptEncryptor.encrypt("validPlainText")
        );
        assertEquals("Master password cannot be null or empty", exception.getMessage());
    }
}
