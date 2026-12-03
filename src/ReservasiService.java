package com.kosmate.service;

import com.kosmate.dao.ReservasiDAO;
import com.kosmate.dao.KamarDAO;
import model.Reservasi;
import model.Kamar;

import java.time.LocalDate;
import java.util.List;

public class ReservasiService {

    private final ReservasiDAO reservasiDAO = new ReservasiDAO();
    private final KamarDAO kamarDAO = new KamarDAO();

    // VALIDASI TANGGAL RESERVASI
    private void validasiTanggal(LocalDate mulai, LocalDate selesai) {

        if (mulai == null || selesai == null) {
            throw new IllegalArgumentException(
                    "Tanggal reservasi tidak boleh kosong.");
        }

        if (!selesai.isAfter(mulai)) {
            throw new IllegalArgumentException(
                    "Tanggal selesai harus setelah tanggal mulai.");
        }
    }

    // MEMERIKSA KETERSEDIAAN KAMAR
    public boolean cekKetersediaanKamar(
            int idKamar,
            LocalDate mulai,
            LocalDate selesai,
            int idReservasiDiabaikan) {

        validasiTanggal(mulai, selesai);

        List<Reservasi> daftar = reservasiDAO.getAllReservasi();

        for (Reservasi r : daftar) {

            if (r.getKamar().getIdKamar() != idKamar) {
                continue;
            }

            if (r.getIdReservasi() == idReservasiDiabaikan) {
                continue;
            }

            String status = r.getStatusReservasi();

            if (!status.equals("DIBOOKING")
                    && !status.equals("CHECK_IN")) {
                continue;
            }

            boolean tanggalBentrok = mulai.isBefore(r.getTanggalSelesai())
                    && selesai.isAfter(r.getTanggalMulai());

            if (tanggalBentrok) {
                return false;
            }
        }

        return true;
    }

    // MENAMBAHKAN RESERVASI
    public boolean tambahReservasi(Reservasi reservasi) {

        if (reservasi == null
                || reservasi.getPenghuni() == null
                || reservasi.getKamar() == null) {
            return false;
        }

        validasiTanggal(
                reservasi.getTanggalMulai(),
                reservasi.getTanggalSelesai());

        boolean tersedia = cekKetersediaanKamar(
                reservasi.getKamar().getIdKamar(),
                reservasi.getTanggalMulai(),
                reservasi.getTanggalSelesai(),
                -1);

        if (!tersedia) {
            System.out.println("Kamar sudah dipesan pada tanggal tersebut.");
            return false;
        }

        return reservasiDAO.tambahReservasi(reservasi);
    }

    // MENGUBAH RESERVASI
    public boolean updateReservasi(Reservasi reservasi) {

        if (reservasi == null) {
            return false;
        }

        validasiTanggal(
                reservasi.getTanggalMulai(),
                reservasi.getTanggalSelesai());

        boolean tersedia = cekKetersediaanKamar(
                reservasi.getKamar().getIdKamar(),
                reservasi.getTanggalMulai(),
                reservasi.getTanggalSelesai(),
                reservasi.getIdReservasi());

        if (!tersedia) {
            System.out.println("Jadwal kamar bertabrakan dengan reservasi lain.");
            return false;
        }

        return reservasiDAO.updateReservasi(reservasi);
    }

    // PROSES CHECK-IN
    public boolean checkIn(Reservasi reservasi) {

        if (reservasi == null
                || !"DIBOOKING".equals(reservasi.getStatusReservasi())) {
            return false;
        }

        Kamar kamar = reservasi.getKamar();
        kamar.setStatusKamar("TERISI");

        boolean kamarBerhasil = kamarDAO.updateKamar(
                kamar, kamar.getJenisKamar());

        if (!kamarBerhasil) {
            return false;
        }

        return reservasiDAO.updateStatusReservasi(
                reservasi.getIdReservasi(), "CHECK_IN");
    }

    // PROSES CHECK-OUT
    public boolean checkOut(Reservasi reservasi) {

        if (reservasi == null
                || !"CHECK_IN".equals(reservasi.getStatusReservasi())) {
            return false;
        }

        Kamar kamar = reservasi.getKamar();
        kamar.setStatusKamar("KOSONG");

        boolean kamarBerhasil = kamarDAO.updateKamar(
                kamar, kamar.getJenisKamar());

        if (!kamarBerhasil) {
            return false;
        }

        return reservasiDAO.updateStatusReservasi(
                reservasi.getIdReservasi(), "SELESAI");
    }

    // MEMBATALKAN RESERVASI
    public boolean batalkanReservasi(int idReservasi) {
        return reservasiDAO.updateStatusReservasi(
                idReservasi, "BATAL");
    }
}