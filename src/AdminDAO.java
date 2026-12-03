package com.kosmate.dao;

import com.kosmate.config.KoneksiDatabase;
import model.Admin;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class AdminDAO {

    // MENCARI ADMIN BERDASARKAN USERNAME
    public Admin getAdminByUsername(String username) {

        String sql = "SELECT * FROM admin WHERE username = ?";

        try (Connection conn = KoneksiDatabase.getConnection()) {

            if (conn == null)
                return null;

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, username);

                try (ResultSet rs = ps.executeQuery()) {

                    if (rs.next()) {

                        return new Admin(
                                rs.getInt("id_admin"),
                                rs.getString("nama"),
                                rs.getString("username"),
                                rs.getString("password_hash"));
                    }
                }
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengambil data admin: " + e.getMessage());
        }

        return null;
    }

    // MENAMBAHKAN ADMIN
    public boolean tambahAdmin(Admin admin) {

        String sql = """
                INSERT INTO admin (nama, username, password_hash)
                VALUES (?, ?, ?)
                """;

        try (Connection conn = KoneksiDatabase.getConnection()) {

            if (conn == null)
                return false;

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, admin.getNama());
                ps.setString(2, admin.getUsername());
                ps.setString(3, admin.getPasswordHash());

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Gagal menambahkan admin: " + e.getMessage());
            return false;
        }
    }

    // MENGUBAH DATA ADMIN
    public boolean updateAdmin(Admin admin) {

        String sql = """
                UPDATE admin
                SET nama = ?, username = ?, password_hash = ?
                WHERE id_admin = ?
                """;

        try (Connection conn = KoneksiDatabase.getConnection()) {

            if (conn == null)
                return false;

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, admin.getNama());
                ps.setString(2, admin.getUsername());
                ps.setString(3, admin.getPasswordHash());
                ps.setInt(4, admin.getIdAdmin());

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengubah data admin: " + e.getMessage());
            return false;
        }
    }
}