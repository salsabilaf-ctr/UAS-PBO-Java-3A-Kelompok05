package com.kosmate.dao;

import com.kosmate.config.KoneksiDatabase;
import model.*;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class KamarDAO {

    // READ: Mengambil seluruh data kamar
    public List<Kamar> getAllKamar() {

        List<Kamar> daftarKamar = new ArrayList<>();

        String sql = "SELECT * FROM kamar ORDER BY nomor_kamar";

        try (Connection conn = KoneksiDatabase.getConnection();
                Statement stmt = conn.createStatement();
                ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {

                int id = rs.getInt("id_kamar");
                String nomor = rs.getString("nomor_kamar");
                String jenis = rs.getString("jenis_kamar");
                double harian = rs.getDouble("tarif_harian");
                double bulanan = rs.getDouble("tarif_bulanan");

                Kamar kamar;

                switch (jenis) {
                    case "AC":
                        kamar = new KamarAC(id, nomor, harian, bulanan);
                        break;

                    case "NON_AC":
                        kamar = new KamarNonAC(id, nomor, harian, bulanan);
                        break;

                    case "ENSUITE":
                        kamar = new KamarEnsuite(id, nomor, harian, bulanan);
                        break;

                    default:
                        continue;
                }

                kamar.setStatusKamar(rs.getString("status_kamar"));
                daftarKamar.add(kamar);
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengambil data kamar: " + e.getMessage());
        }

        return daftarKamar;
    }

    // CREATE: Menambahkan kamar
    public boolean tambahKamar(Kamar kamar, String jenis) {

        String sql = "INSERT INTO kamar "
                + "(nomor_kamar, jenis_kamar, tarif_harian, "
                + "tarif_bulanan, status_kamar) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = KoneksiDatabase.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kamar.getNomorKamar());
            ps.setString(2, jenis);
            ps.setDouble(3, kamar.getTarifHarian());
            ps.setDouble(4, kamar.getTarifBulanan());
            ps.setString(5, kamar.getStatusKamar());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal menambahkan kamar: " + e.getMessage());
            return false;
        }
    }

    // UPDATE: Mengubah data kamar
    public boolean updateKamar(Kamar kamar, String jenis) {

        String sql = "UPDATE kamar SET nomor_kamar = ?, "
                + "jenis_kamar = ?, tarif_harian = ?, "
                + "tarif_bulanan = ?, status_kamar = ? "
                + "WHERE id_kamar = ?";

        try (Connection conn = KoneksiDatabase.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, kamar.getNomorKamar());
            ps.setString(2, jenis);
            ps.setDouble(3, kamar.getTarifHarian());
            ps.setDouble(4, kamar.getTarifBulanan());
            ps.setString(5, kamar.getStatusKamar());
            ps.setInt(6, kamar.getIdKamar());

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal mengubah kamar: " + e.getMessage());
            return false;
        }
    }

    // DELETE: Menghapus kamar
    public boolean hapusKamar(int idKamar) {

        String sql = "DELETE FROM kamar WHERE id_kamar = ?";

        try (Connection conn = KoneksiDatabase.getConnection();
                PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, idKamar);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.out.println("Gagal menghapus kamar: " + e.getMessage());
            return false;
        }
    }
}