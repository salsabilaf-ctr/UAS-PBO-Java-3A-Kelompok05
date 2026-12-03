package model;

import java.time.LocalDate;

public class Pembayaran {

    private int idPembayaran;
    private Tagihan tagihan;
    private LocalDate tanggalBayar;
    private double jumlahBayar;
    private String metodePembayaran;

    public Pembayaran(int idPembayaran, Tagihan tagihan,
            LocalDate tanggalBayar,
            double jumlahBayar,
            String metodePembayaran) {

        this.idPembayaran = idPembayaran;
        this.tagihan = tagihan;
        this.tanggalBayar = tanggalBayar;
        this.jumlahBayar = jumlahBayar;
        this.metodePembayaran = metodePembayaran;
    }

    public int getIdPembayaran() {
        return idPembayaran;
    }

    public Tagihan getTagihan() {
        return tagihan;
    }

    public LocalDate getTanggalBayar() {
        return tanggalBayar;
    }

    public double getJumlahBayar() {
        return jumlahBayar;
    }

    public String getMetodePembayaran() {
        return metodePembayaran;
    }
}
