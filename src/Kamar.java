package model;

public abstract class Kamar {

    // Atribut
    private int idKamar;
    private String nomorKamar;
    private double tarifHarian;
    private double tarifBulanan;
    private String statusKamar;

    // Constructor
    public Kamar(int idKamar, String nomorKamar,
            double tarifHarian, double tarifBulanan) {

        this.idKamar = idKamar;
        this.nomorKamar = nomorKamar;
        this.tarifHarian = tarifHarian;
        this.tarifBulanan = tarifBulanan;
        this.statusKamar = "KOSONG";
    }

    // Getter dan Setter
    public int getIdKamar() {
        return idKamar;
    }

    public void setIdKamar(int idKamar) {
        this.idKamar = idKamar;
    }

    public String getNomorKamar() {
        return nomorKamar;
    }

    public void setNomorKamar(String nomorKamar) {
        this.nomorKamar = nomorKamar;
    }

    public double getTarifHarian() {
        return tarifHarian;
    }

    public void setTarifHarian(double tarifHarian) {
        this.tarifHarian = tarifHarian;
    }

    public double getTarifBulanan() {
        return tarifBulanan;
    }

    public void setTarifBulanan(double tarifBulanan) {
        this.tarifBulanan = tarifBulanan;
    }

    public String getStatusKamar() {
        return statusKamar;
    }

    public void setStatusKamar(String statusKamar) {
        this.statusKamar = statusKamar;
    }

    // Method abstrak
    public abstract double hitungSewa(int jumlah, boolean bulanan);

    public abstract String getJenisKamar();

}