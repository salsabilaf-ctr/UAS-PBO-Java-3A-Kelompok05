package com.kosmate.dao;

import com.kosmate.config.KoneksiDatabase;
import model.Pembayaran;
import model.Tagihan;
import model.Reservasi;
import model.Penghuni;
import model.Kamar;
import model.KamarAC;
import model.KamarNonAC;
import model.KamarEnsuite;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PembayaranDAO {

    public List<Pembayaran> getAllPembayaran() {
        List<Pembayaran> daftarPembayaran = new ArrayList<>();

        String sql = """
                SELECT
                    p.id_pembayaran,
                    p.tanggal_bayar,
                    p.jumlah_bayar,
                    p.metode_pembayaran,

                    t.id_tagihan,
                    t.tanggal_tagihan,
                    t.tanggal_jatuh_tempo,
                    t.biaya_sewa,
                    t.biaya_utility,
                    t.biaya_wifi,

                    r.id_reservasi,
                    r.tanggal_mulai,
                    r.tanggal_selesai,
                    r.periode_sewa,
                    r.status_reservasi,

                    h.id_penghuni,
                    h.nama,
                    h.nik,
                    h.no_hp,
                    h.alamat,

                    k.id_kamar,
                    k.nomor_kamar,
                    k.jenis_kamar,
                    k.tarif_harian,
                    k.tarif_bulanan,
                    k.status_kamar

                FROM pembayaran p
                JOIN tagihan t ON p.id_tagihan = t.id_tagihan
                JOIN reservasi r ON t.id_reservasi = r.id_reservasi
                JOIN penghuni h ON r.id_penghuni = h.id_penghuni
                JOIN kamar k ON r.id_kamar = k.id_kamar

                ORDER BY p.tanggal_bayar DESC
                """;

        try (Connection conn = KoneksiDatabase.getConnection()) {

            if (conn == null) {
                return daftarPembayaran;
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
                            rs.getString("periode_sewa"));

                    reservasi.setStatusReservasi(
                            rs.getString("status_reservasi"));

                    Tagihan tagihan = new Tagihan(
                            rs.getInt("id_tagihan"),
                            reservasi,
                            rs.getDate("tanggal_tagihan").toLocalDate(),
                            rs.getDate("tanggal_jatuh_tempo").toLocalDate(),
                            rs.getDouble("biaya_sewa"),
                            rs.getDouble("biaya_utility"),
                            rs.getDouble("biaya_wifi"));

                    Pembayaran pembayaran = new Pembayaran(
                            rs.getInt("id_pembayaran"),
                            tagihan,
                            rs.getDate("tanggal_bayar").toLocalDate(),
                            rs.getDouble("jumlah_bayar"),
                            rs.getString("metode_pembayaran"));

                    daftarPembayaran.add(pembayaran);
                }
            }

        } catch (SQLException e) {
            System.out.println(
                    "Gagal mengambil data pembayaran: " + e.getMessage());
        }

        return daftarPembayaran;
    }

    public boolean tambahPembayaran(Pembayaran pembayaran) {
        String sql = """
                INSERT INTO pembayaran
                (id_tagihan, tanggal_bayar, jumlah_bayar, metode_pembayaran)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection conn = KoneksiDatabase.getConnection()) {

            if (conn == null) {
                return false;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, pembayaran.getTagihan().getIdTagihan());
                ps.setDate(2, Date.valueOf(pembayaran.getTanggalBayar()));
                ps.setDouble(3, pembayaran.getJumlahBayar());
                ps.setString(4, pembayaran.getMetodePembayaran());

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println(
                    "Gagal menambahkan pembayaran: " + e.getMessage());
            return false;
        }
    }

    public boolean hapusPembayaran(int idPembayaran) {
        String sql = "DELETE FROM pembayaran WHERE id_pembayaran = ?";

        try (Connection conn = KoneksiDatabase.getConnection()) {

            if (conn == null) {
                return false;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, idPembayaran);
                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println(
                    "Gagal menghapus pembayaran: " + e.getMessage());
            return false;
        }
    }
}