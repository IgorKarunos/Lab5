package com.crypto.lab5;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class HashChainGenerator {

    public static void main(String[] args) {
        String password = "secret";
        int chainLength = 5;

        System.out.println("Пароль: " + password);
        System.out.println("Длина цепочки: " + chainLength);
        System.out.println("\n=== Цепочка хешей ===\n");

        String current = password;
        System.out.println("H^0(password) = " + current);

        for (int i = 1; i <= chainLength; i++) {
            current = hash(current);
            System.out.println("H^" + i + "(password) = " + current);
        }

        System.out.println("\n=== Для тестирования API ===\n");
        System.out.println("При регистрации передаем:");
        System.out.println("  username: alice");
        System.out.println("  password: secret");
        System.out.println("  chainLength: 5");
        System.out.println("\nСервер сохранит H^5(password)");
        System.out.println("\nДля первого логина передаем H^4(password):");
        System.out.println("  username: alice");
        System.out.println("  hashValue: " + getHashAtLevel(password, 4));
        System.out.println("\nДля второго логина передаем H^3(password):");
        System.out.println("  username: alice");
        System.out.println("  hashValue: " + getHashAtLevel(password, 3));
    }

    private static String hash(String input) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hashBytes = digest.digest(input.getBytes(StandardCharsets.UTF_8));
            return bytesToHex(hashBytes);
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA-256 not found", e);
        }
    }

    private static String getHashAtLevel(String password, int level) {
        String current = password;
        for (int i = 0; i < level; i++) {
            current = hash(current);
        }
        return current;
    }

    private static String bytesToHex(byte[] bytes) {
        StringBuilder hexString = new StringBuilder();
        for (byte b : bytes) {
            String hex = Integer.toHexString(0xff & b);
            if (hex.length() == 1) {
                hexString.append('0');
            }
            hexString.append(hex);
        }
        return hexString.toString();
    }
}
