package model;

import java.time.LocalDate;

public class Tagihan {

    private int idTagihan;
    private Reservasi reservasi;
    private LocalDate tanggalTagihan;
    private LocalDate tanggalJatuhTempo;
    private double biayaSewa;
    private double biayaUtility;
    private double biayaWifi;

    public Tagihan(int idTagihan, Reservasi reservasi,
            LocalDate tanggalTagihan,
            LocalDate tanggalJatuhTempo,
            double biayaSewa,
            double biayaUtility,
            double biayaWifi) {

        this.idTagihan = idTagihan;
        this.reservasi = reservasi;
        this.tanggalTagihan = tanggalTagihan;
        this.tanggalJatuhTempo = tanggalJatuhTempo;
        this.biayaSewa = biayaSewa;
        this.biayaUtility = biayaUtility;
        this.biayaWifi = biayaWifi;
    }

    public double hitungTotalTagihan() {
        return biayaSewa + biayaUtility + biayaWifi;
    }

    public double hitungSisaTagihan(double totalPembayaran) {
        return Math.max(0, hitungTotalTagihan() - totalPembayaran);
    }

    public String getStatusTagihan(double totalPembayaran) {

        double sisa = hitungSisaTagihan(totalPembayaran);

        if (sisa <= 0) {
            return "LUNAS";
        } else if (LocalDate.now().isAfter(tanggalJatuhTempo)) {
            return "TERLAMBAT";
        } else {
            return "BELUM LUNAS";
        }
    }

    public int getIdTagihan() {
        return idTagihan;
    }

    public Reservasi getReservasi() {
        return reservasi;
    }

    public LocalDate getTanggalTagihan() {
        return tanggalTagihan;
    }

    public LocalDate getTanggalJatuhTempo() {
        return tanggalJatuhTempo;
    }

    public double getBiayaSewa() {
        return biayaSewa;
    }

    public double getBiayaUtility() {
        return biayaUtility;
    }

    public double getBiayaWifi() {
        return biayaWifi;
    }
}