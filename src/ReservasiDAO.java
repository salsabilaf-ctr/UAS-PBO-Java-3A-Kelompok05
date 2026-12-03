package com.kosmate.dao;

import com.kosmate.config.KoneksiDatabase;
import model.*;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class ReservasiDAO {

    // MENAMPILKAN SEMUA DATA RESERVASI
    public List<Reservasi> getAllReservasi() {

        List<Reservasi> daftarReservasi = new ArrayList<>();

        String sql = """
                SELECT
                    r.id_reservasi,
                    r.tanggal_mulai,
                    r.tanggal_selesai,
                    r.periode_sewa,
                    r.status_reservasi,
                    r.menggunakan_wifi,

                    p.id_penghuni,
                    p.nama,
                    p.nik,
                    p.no_hp,
                    p.alamat,

                    k.id_kamar,
                    k.nomor_kamar,
                    k.jenis_kamar,
                    k.tarif_harian,
                    k.tarif_bulanan,
                    k.status_kamar

                FROM reservasi r
                JOIN penghuni p ON r.id_penghuni = p.id_penghuni
                JOIN kamar k ON r.id_kamar = k.id_kamar
                ORDER BY r.id_reservasi DESC
                """;

        try (Connection conn = KoneksiDatabase.getConnection()) {

            if (conn == null)
                return daftarReservasi;

            try (PreparedStatement ps = conn.prepareStatement(sql);
                    ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {

                    Penghuni penghuni = new Penghuni(
                            rs.getInt("id_penghuni"),
                            rs.getString("nama"),
                            rs.getString("nik"),
                            rs.getString("no_hp"),
                            rs.getString("alamat"));

                    String jenis = rs.getString("jenis_kamar");
                    Kamar kamar;

                    switch (jenis) {
                        case "AC":
                            kamar = new KamarAC(
                                    rs.getInt("id_kamar"),
                                    rs.getString("nomor_kamar"),
                                    rs.getDouble("tarif_harian"),
                                    rs.getDouble("tarif_bulanan"));
                            break;

                        case "NON_AC":
                            kamar = new KamarNonAC(
                                    rs.getInt("id_kamar"),
                                    rs.getString("nomor_kamar"),
                                    rs.getDouble("tarif_harian"),
                                    rs.getDouble("tarif_bulanan"));
                            break;

                        case "ENSUITE":
                            kamar = new KamarEnsuite(
                                    rs.getInt("id_kamar"),
                                    rs.getString("nomor_kamar"),
                                    rs.getDouble("tarif_harian"),
                                    rs.getDouble("tarif_bulanan"));
                            break;

                        default:
                            continue;
                    }

                    kamar.setStatusKamar(rs.getString("status_kamar"));

                    Reservasi reservasi = new Reservasi(
                            rs.getInt("id_reservasi"),
                            penghuni,
                            kamar,
                            rs.getDate("tanggal_mulai").toLocalDate(),
                            rs.getDate("tanggal_selesai").toLocalDate(),
                            rs.getString("periode_sewa"),
                            rs.getBoolean("menggunakan_wifi"));

                    reservasi.setStatusReservasi(rs.getString("status_reservasi"));

                    daftarReservasi.add(reservasi);
                }
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengambil data reservasi: " + e.getMessage());
        }

        return daftarReservasi;
    }

    // MENAMBAHKAN RESERVASI
    public boolean tambahReservasi(Reservasi reservasi) {

        String sql = """
                INSERT INTO reservasi
                (id_penghuni, id_kamar, tanggal_mulai, tanggal_selesai,
                 periode_sewa, menggunakan_wifi, status_reservasi)
                VALUES (?, ?, ?, ?, ?, ?, 'DIBOOKING')
                """;

        try (Connection conn = KoneksiDatabase.getConnection()) {

            if (conn == null)
                return false;

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, reservasi.getPenghuni().getIdPenghuni());
                ps.setInt(2, reservasi.getKamar().getIdKamar());
                ps.setDate(3, Date.valueOf(reservasi.getTanggalMulai()));
                ps.setDate(4, Date.valueOf(reservasi.getTanggalSelesai()));
                ps.setString(5, reservasi.getPeriodeSewa());
                ps.setBoolean(6, reservasi.isMenggunakanWifi());

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Gagal menambahkan reservasi: " + e.getMessage());
            return false;
        }
    }

    // MENGUBAH DATA RESERVASI
    public boolean updateReservasi(Reservasi reservasi) {

        String sql = """
                UPDATE reservasi
                SET id_penghuni = ?,
                    id_kamar = ?,
                    tanggal_mulai = ?,
                    tanggal_selesai = ?,
                    periode_sewa = ?,
                    menggunakan_wifi = ?
                WHERE id_reservasi = ?
                """;

        try (Connection conn = KoneksiDatabase.getConnection()) {

            if (conn == null)
                return false;

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, reservasi.getPenghuni().getIdPenghuni());
                ps.setInt(2, reservasi.getKamar().getIdKamar());
                ps.setDate(3, Date.valueOf(reservasi.getTanggalMulai()));
                ps.setDate(4, Date.valueOf(reservasi.getTanggalSelesai()));
                ps.setString(5, reservasi.getPeriodeSewa());
                ps.setBoolean(6, reservasi.isMenggunakanWifi());
                ps.setInt(7, reservasi.getIdReservasi());

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengubah reservasi: " + e.getMessage());
            return false;
        }
    }

    // MENGUBAH STATUS RESERVASI
    public boolean updateStatusReservasi(int idReservasi, String status) {

        String sql = """
                UPDATE reservasi
                SET status_reservasi = ?
                WHERE id_reservasi = ?
                """;

        try (Connection conn = KoneksiDatabase.getConnection()) {

            if (conn == null)
                return false;

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setString(1, status);
                ps.setInt(2, idReservasi);

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengubah status reservasi: " + e.getMessage());
            return false;
        }
    }

    // MENGHAPUS RESERVASI
    public boolean hapusReservasi(int idReservasi) {

        String sql = "DELETE FROM reservasi WHERE id_reservasi = ?";

        try (Connection conn = KoneksiDatabase.getConnection()) {

            if (conn == null)
                return false;

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, idReservasi);

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Gagal menghapus reservasi: " + e.getMessage());
            return false;
        }
    }
}