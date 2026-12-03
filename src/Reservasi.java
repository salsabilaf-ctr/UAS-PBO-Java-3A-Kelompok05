package model;

import java.time.LocalDate;

public class Reservasi {

    private int idReservasi;
    private Penghuni penghuni;
    private Kamar kamar;
    private LocalDate tanggalMulai;
    private LocalDate tanggalSelesai;
    private String periodeSewa;
    private String statusReservasi;
    private boolean menggunakanWifi;

    // CONSTRUCTOR LAMA
    // Tetap dipertahankan agar kode lain yang memakainya tidak rusak.
    public Reservasi(
            int idReservasi,
            Penghuni penghuni,
            Kamar kamar,
            LocalDate tanggalMulai,
            LocalDate tanggalSelesai,
            String periodeSewa) {

        this(
                idReservasi,
                penghuni,
                kamar,
                tanggalMulai,
                tanggalSelesai,
                periodeSewa,
                true);
    }

    // CONSTRUCTOR BARU DENGAN PILIHAN WIFI
    public Reservasi(
            int idReservasi,
            Penghuni penghuni,
            Kamar kamar,
            LocalDate tanggalMulai,
            LocalDate tanggalSelesai,
            String periodeSewa,
            boolean menggunakanWifi) {

        this.idReservasi = idReservasi;
        this.penghuni = penghuni;
        this.kamar = kamar;
        this.tanggalMulai = tanggalMulai;
        this.tanggalSelesai = tanggalSelesai;
        this.periodeSewa = periodeSewa;
        this.statusReservasi = "DIBOOKING";
        this.menggunakanWifi = menggunakanWifi;
    }

    // PROSES CHECK-IN
    public void checkIn() {
        this.statusReservasi = "CHECK_IN";
    }

    // PROSES CHECK-OUT
    public void checkOut() {
        this.statusReservasi = "SELESAI";
    }

    // GETTER DAN SETTER
    public int getIdReservasi() {
        return idReservasi;
    }

    public void setIdReservasi(int idReservasi) {
        this.idReservasi = idReservasi;
    }

    public Penghuni getPenghuni() {
        return penghuni;
    }

    public void setPenghuni(Penghuni penghuni) {
        this.penghuni = penghuni;
    }

    public Kamar getKamar() {
        return kamar;
    }

    public void setKamar(Kamar kamar) {
        this.kamar = kamar;
    }

    public LocalDate getTanggalMulai() {
        return tanggalMulai;
    }

    public void setTanggalMulai(LocalDate tanggalMulai) {
        this.tanggalMulai = tanggalMulai;
    }

    public LocalDate getTanggalSelesai() {
        return tanggalSelesai;
    }

    public void setTanggalSelesai(LocalDate tanggalSelesai) {
        this.tanggalSelesai = tanggalSelesai;
    }

    public String getPeriodeSewa() {
        return periodeSewa;
    }

    public void setPeriodeSewa(String periodeSewa) {
        this.periodeSewa = periodeSewa;
    }

    public String getStatusReservasi() {
        return statusReservasi;
    }

    public void setStatusReservasi(String statusReservasi) {
        this.statusReservasi = statusReservasi;
    }

    public boolean isMenggunakanWifi() {
        return menggunakanWifi;
    }
}