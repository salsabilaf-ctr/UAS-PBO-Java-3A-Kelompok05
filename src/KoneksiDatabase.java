package com.kosmate.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class KoneksiDatabase {

    private static final String URL = "jdbc:mysql://localhost:3306/kosmate_db";

    private static final String USER = "root";

    private static final String PASSWORD = "";

    public static Connection getConnection() {

        try {
            Connection conn = DriverManager.getConnection(
                    URL, USER, PASSWORD);

            System.out.println("Koneksi database berhasil!");
            return conn;

        } catch (SQLException e) {

            System.out.println("Koneksi database gagal!");
            System.out.println(e.getMessage());

            return null;
        }
    }
}