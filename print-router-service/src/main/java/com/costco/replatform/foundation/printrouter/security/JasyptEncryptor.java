package com.costco.replatform.foundation.printrouter.security;

import org.jasypt.encryption.pbe.StandardPBEStringEncryptor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public final class JasyptEncryptor {

   // private static final String ALGORITHM = "PBEWithMD5AndDES";

    private JasyptEncryptor() {
        // Prevent instantiation
    }
    
//    @Value("${print.auth.encrypt.algorithm}")
//	private String algorithm;

    @Value("${print.auth.encrypt.masterkey}")
   	private String masterKey;
    /**
     * Encrypt plain text using the provided master password.
     *
     * @param plainText Value to encrypt
     * @param masterPassword Jasypt master password
     * @return Encrypted string
     */
    public  String encrypt(String plainText) {

        if (plainText == null || plainText.isBlank()) {
            throw new IllegalArgumentException("Plain text cannot be null or empty");
        }

        StandardPBEStringEncryptor encryptor = getEncryptor(masterKey);
        return encryptor.encrypt(plainText);
    }

    /**
     * Decrypt encrypted text using the provided master password.
     *
     * @param encryptedText Encrypted value
     * @param masterPassword Jasypt master password
     * @return Decrypted string
     */
    public  String decrypt(String encryptedText) {

        if (encryptedText == null || encryptedText.isBlank()) {
            throw new IllegalArgumentException("Encrypted text cannot be null or empty");
        }

        StandardPBEStringEncryptor encryptor = getEncryptor(masterKey);
        return encryptor.decrypt(encryptedText);
    }

    private  StandardPBEStringEncryptor getEncryptor(String masterPassword) {

        if (masterPassword == null || masterPassword.isBlank()) {
            throw new IllegalArgumentException("Master password cannot be null or empty");
        }

        StandardPBEStringEncryptor encryptor =
                new StandardPBEStringEncryptor();

       // encryptor.setAlgorithm(ALGORITHM);
        encryptor.setPassword(masterPassword);

        return encryptor;
    }
}

