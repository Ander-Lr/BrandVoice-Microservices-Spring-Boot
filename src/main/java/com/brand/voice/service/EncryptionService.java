package com.brand.voice.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Arrays;

@Service
public class EncryptionService {

    private static final String ALGORITHM = "AES";

    @Value("${application.security.encryption.key:12345678901234567890123456789012}")
    private String encryptionKey;

    public byte[] encrypt(String data) {
        if (data == null) return null;
        try {
            Key key = generateKey();
            Cipher c = Cipher.getInstance(ALGORITHM);
            c.init(Cipher.ENCRYPT_MODE, key);
            return c.doFinal(data.getBytes(StandardCharsets.UTF_8));
        } catch (Exception e) {
            throw new RuntimeException("Error encrypting data", e);
        }
    }

    public String decrypt(byte[] encryptedData) {
        if (encryptedData == null) return null;
        try {
            Key key = generateKey();
            Cipher c = Cipher.getInstance(ALGORITHM);
            c.init(Cipher.DECRYPT_MODE, key);
            byte[] decValue = c.doFinal(encryptedData);
            return new String(decValue, StandardCharsets.UTF_8);
        } catch (Exception e) {
            throw new RuntimeException("Error decrypting data", e);
        }
    }

    private Key generateKey() {
        // Ensure the key length is 32 bytes for AES-256 (or 16 for AES-128)
        byte[] keyBytes = Arrays.copyOf(encryptionKey.getBytes(StandardCharsets.UTF_8), 32);
        return new SecretKeySpec(keyBytes, ALGORITHM);
    }
}
