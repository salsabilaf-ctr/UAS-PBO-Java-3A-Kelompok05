package com.kosmate.service;

import com.kosmate.dao.AdminDAO;
import model.Admin;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class AuthService {

    private final AdminDAO adminDAO = new AdminDAO();

    public String hashPassword(String password) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            byte[] hash = md.digest(
                    password.getBytes(StandardCharsets.UTF_8));

            StringBuilder hexString = new StringBuilder();

            for (byte b : hash) {
                String hex = Integer.toHexString(0xff & b);

                if (hex.length() == 1) {
                    hexString.append('0');
                }

                hexString.append(hex);
            }

            return hexString.toString();

        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("Gagal melakukan hashing password.", e);
        }
    }

    public boolean login(String username, String password) {
        if (username == null || username.isBlank()
                || password == null || password.isBlank()) {
            return false;
        }

        Admin admin = adminDAO.getAdminByUsername(username);

        if (admin == null) {
            return false;
        }

        String passwordHash = hashPassword(password);

        return passwordHash.equals(admin.getPasswordHash());
    }
}
