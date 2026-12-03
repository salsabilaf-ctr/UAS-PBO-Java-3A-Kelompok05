package com.kosmate.dao;

import com.kosmate.config.KoneksiDatabase;
import model.Tagihan;
import model.Reservasi;
import model.Penghuni;
import model.Kamar;
import model.KamarAC;
import model.KamarNonAC;
import model.KamarEnsuite;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Date;
import java.util.ArrayList;
import java.util.List;

public class TagihanDAO {

    // MENAMPILKAN SEMUA TAGIHAN
    public List<Tagihan> getAllTagihan() {

        List<Tagihan> daftarTagihan = new ArrayList<>();

        String sql = """
                SELECT
                    t.*,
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
                FROM tagihan t
                JOIN reservasi r ON t.id_reservasi = r.id_reservasi
                JOIN penghuni p ON r.id_penghuni = p.id_penghuni
                JOIN kamar k ON r.id_kamar = k.id_kamar
                ORDER BY t.id_tagihan DESC
                """;

        try (Connection conn = KoneksiDatabase.getConnection()) {

            if (conn == null)
                return daftarTagihan;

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

                    daftarTagihan.add(tagihan);
                }
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengambil tagihan: " + e.getMessage());
        }

        return daftarTagihan;
    }

    // MENAMBAHKAN TAGIHAN
    public boolean tambahTagihan(Tagihan tagihan, int idTarif,
            java.time.LocalDate periodeMulai,
            java.time.LocalDate periodeSelesai,
            int jumlahPeriode) {

        String sql = """
                INSERT INTO tagihan (
                    id_reservasi, id_tarif, tanggal_tagihan,
                    tanggal_jatuh_tempo, periode_mulai,
                    periode_selesai, jumlah_periode, periode_sewa,
                    biaya_sewa, biaya_utility, biaya_wifi, total_tagihan
                )
                VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)
                """;

        try (Connection conn = KoneksiDatabase.getConnection()) {

            if (conn == null)
                return false;

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, tagihan.getReservasi().getIdReservasi());
                ps.setInt(2, idTarif);
                ps.setDate(3, Date.valueOf(tagihan.getTanggalTagihan()));
                ps.setDate(4, Date.valueOf(tagihan.getTanggalJatuhTempo()));
                ps.setDate(5, Date.valueOf(periodeMulai));
                ps.setDate(6, Date.valueOf(periodeSelesai));
                ps.setInt(7, jumlahPeriode);
                ps.setString(8, tagihan.getReservasi().getPeriodeSewa());
                ps.setDouble(9, tagihan.getBiayaSewa());
                ps.setDouble(10, tagihan.getBiayaUtility());
                ps.setDouble(11, tagihan.getBiayaWifi());
                ps.setDouble(12, tagihan.hitungTotalTagihan());

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Gagal menambahkan tagihan: " + e.getMessage());
            return false;
        }
    }

    // MENGHAPUS TAGIHAN
    public boolean hapusTagihan(int idTagihan) {

        String sql = "DELETE FROM tagihan WHERE id_tagihan = ?";

        try (Connection conn = KoneksiDatabase.getConnection()) {

            if (conn == null)
                return false;

            try (PreparedStatement ps = conn.prepareStatement(sql)) {

                ps.setInt(1, idTagihan);

                return ps.executeUpdate() > 0;
            }

        } catch (SQLException e) {
            System.out.println("Gagal menghapus tagihan: " + e.getMessage());
            return false;
        }
    }

    // MENGAMBIL ID TARIF YANG SEDANG AKTIF
    public int getIdTarifAktif() {

        String sql = """
                SELECT id_tarif
                FROM tarif_tambahan
                WHERE aktif = 1
                ORDER BY berlaku_mulai DESC
                LIMIT 1
                """;

        try (Connection conn = KoneksiDatabase.getConnection()) {

            if (conn == null) {
                return -1;
            }

            try (PreparedStatement ps = conn.prepareStatement(sql);
                    ResultSet rs = ps.executeQuery()) {

                if (rs.next()) {
                    return rs.getInt("id_tarif");
                }
            }

        } catch (SQLException e) {
            System.out.println("Gagal mengambil tarif aktif: "
                    + e.getMessage());
        }

        return -1;
    }
}