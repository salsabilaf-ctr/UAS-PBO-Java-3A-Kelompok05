package com.kosmate.dao;

import com.kosmate.config.KoneksiDatabase;
import model.Penghuni;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class PenghuniDAO {

    // MENAMPILKAN SEMUA DATA PENGHUNI
    public List<Penghuni> getAllPenghuni() {

        List<Penghuni> daftarPenghuni = new ArrayList<>();

        String sql = "SELECT * FROM penghuni";

        try (Connection conn = KoneksiDatabase.getConnection()) {

            if (conn == null) {
                return daftarPenghuni;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql);
                    ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Penghuni penghuni = new Penghuni(
                            rs.getInt("id_penghuni"),
                            rs.getString("nama"),
                            rs.getString("nik"),
                            rs.getString("no_hp"),
                            rs.getString("alamat"));

                    daftarPenghuni.add(penghuni);
                }
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengambil data penghuni: " + e.getMessage());
        }

        return daftarPenghuni;
    }

    // MENAMBAHKAN DATA PENGHUNI
    public boolean tambahPenghuni(Penghuni penghuni) {

        String sql = "INSERT INTO penghuni (nama, nik, no_hp, alamat) VALUES (?, ?, ?, ?)";

        try (Connection conn = KoneksiDatabase.getConnection()) {

            if (conn == null)
                return false;

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, penghuni.getNama());
                ps.setString(2, penghuni.getNik());
                ps.setString(3, penghuni.getNoHP());
                ps.setString(4, penghuni.getAlamat());

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Gagal menambahkan penghuni: " + e.getMessage());
            return false;
        }
    }

    // MENGUBAH DATA PENGHUNI
    public boolean updatePenghuni(Penghuni penghuni) {

        String sql = "UPDATE penghuni SET nama=?, nik=?, no_hp=?, alamat=? WHERE id_penghuni=?";

        try (Connection conn = KoneksiDatabase.getConnection()) {

            if (conn == null)
                return false;

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, penghuni.getNama());
                ps.setString(2, penghuni.getNik());
                ps.setString(3, penghuni.getNoHP());
                ps.setString(4, penghuni.getAlamat());
                ps.setInt(5, penghuni.getIdPenghuni());

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengubah data penghuni: " + e.getMessage());
            return false;
        }
    }

    // MENGHAPUS DATA PENGHUNI
    public boolean hapusPenghuni(int idPenghuni) {

        String sql = "DELETE FROM penghuni WHERE id_penghuni=?";

        try (Connection conn = KoneksiDatabase.getConnection()) {

            if (conn == null)
                return false;

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, idPenghuni);

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Gagal menghapus penghuni: " + e.getMessage());
            return false;
        }
    }
}