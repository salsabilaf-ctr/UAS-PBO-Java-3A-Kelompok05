package com.kosmate.service;

import com.kosmate.dao.TagihanDAO;
import com.kosmate.dao.PembayaranDAO;
import model.Tagihan;
import model.Pembayaran;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class LaporanService {

    private final TagihanDAO tagihanDAO = new TagihanDAO();
    private final PembayaranDAO pembayaranDAO = new PembayaranDAO();

    // MENGHITUNG TOTAL PEMBAYARAN
    public double hitungTotalPembayaran(int idTagihan) {

        double total = 0;
        List<Pembayaran> daftar = pembayaranDAO.getAllPembayaran();

        for (Pembayaran p : daftar) {
            if (p.getTagihan() != null
                    && p.getTagihan().getIdTagihan() == idTagihan) {
                total += p.getJumlahBayar();
            }
        }

        return total;
    }

    // MENGHITUNG SISA TAGIHAN
    public double hitungSisaTagihan(Tagihan tagihan) {

        if (tagihan == null)
            return 0;

        double totalPembayaran = hitungTotalPembayaran(tagihan.getIdTagihan());

        return tagihan.hitungSisaTagihan(totalPembayaran);
    }

    // MENENTUKAN STATUS TAGIHAN
    public String tentukanStatusTagihan(Tagihan tagihan) {

        if (tagihan == null)
            return "TIDAK VALID";

        double sisa = hitungSisaTagihan(tagihan);

        if (sisa <= 0) {
            return "LUNAS";
        }

        if (LocalDate.now().isAfter(tagihan.getTanggalJatuhTempo())) {
            return "TERLAMBAT";
        }

        return "BELUM LUNAS";
    }

    // MENGAMBIL DAFTAR TAGIHAN TERLAMBAT
    public List<Tagihan> getTagihanTerlambat() {

        List<Tagihan> daftarTerlambat = new ArrayList<>();
        List<Tagihan> semuaTagihan = tagihanDAO.getAllTagihan();

        for (Tagihan tagihan : semuaTagihan) {
            if ("TERLAMBAT".equals(tentukanStatusTagihan(tagihan))) {
                daftarTerlambat.add(tagihan);
            }
        }

        return daftarTerlambat;
    }

    // MENGHITUNG TOTAL PENDAPATAN
    public double hitungTotalPendapatan() {

        double total = 0;
        List<Pembayaran> daftar = pembayaranDAO.getAllPembayaran();

        for (Pembayaran pembayaran : daftar) {
            total += pembayaran.getJumlahBayar();
        }

        return total;
    }

    // MENGHITUNG TOTAL SELURUH TAGIHAN
    public double hitungTotalTagihan() {

        double total = 0;

        List<Tagihan> daftar = tagihanDAO.getAllTagihan();

        for (Tagihan tagihan : daftar) {
            total += tagihan.hitungTotalTagihan();
        }

        return total;
    }

    // MENGHITUNG TOTAL SISA TAGIHAN
    public double hitungTotalSisaTagihan() {

        double total = 0;

        List<Tagihan> daftar = tagihanDAO.getAllTagihan();

        for (Tagihan tagihan : daftar) {
            total += hitungSisaTagihan(tagihan);
        }

        return total;
    }

    // MENGAMBIL DAFTAR TAGIHAN YANG BELUM LUNAS
    public List<Tagihan> getTagihanBelumLunas() {

        List<Tagihan> daftarBelumLunas = new ArrayList<>();
        List<Tagihan> semuaTagihan = tagihanDAO.getAllTagihan();

        for (Tagihan tagihan : semuaTagihan) {
            if (!"LUNAS".equals(tentukanStatusTagihan(tagihan))) {
                daftarBelumLunas.add(tagihan);
            }
        }

        return daftarBelumLunas;
    }
}