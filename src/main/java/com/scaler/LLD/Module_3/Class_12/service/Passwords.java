package com.scaler.LLD.Module_3.Class_12.service;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

/** Salted, slow password hashing with the JDK's PBKDF2 (the class on sign-up used bcrypt). */
final class Passwords {
    private static final SecureRandom RANDOM = new SecureRandom();
    private static final int ITERATIONS = 100_000;

    private Passwords() {
    }

    static String hash(String password) {
        byte[] salt = new byte[16];
        RANDOM.nextBytes(salt);
        return Base64.getEncoder().encodeToString(salt) + "$" + pbkdf2(password, salt);
    }

    static boolean matches(String password, String stored) {
        String[] parts = stored.split("\\$");
        String attempt = pbkdf2(password, Base64.getDecoder().decode(parts[0]));
        return MessageDigest.isEqual(attempt.getBytes(), parts[1].getBytes());
    }

    private static String pbkdf2(String password, byte[] salt) {
        try {
            PBEKeySpec spec = new PBEKeySpec(password.toCharArray(), salt, ITERATIONS, 256);
            byte[] hash = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
            return Base64.getEncoder().encodeToString(hash);
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
    }
}
