package model;

public class Penghuni {

    private int idPenghuni;
    private String nama;
    private String nik;
    private String noHP;
    private String alamat;

    public Penghuni(int idPenghuni, String nama,
            String nik, String noHP, String alamat) {

        this.idPenghuni = idPenghuni;
        this.nama = nama;
        this.nik = nik;
        this.noHP = noHP;
        this.alamat = alamat;
    }

    public int getIdPenghuni() {
        return idPenghuni;
    }

    public void setIdPenghuni(int idPenghuni) {
        this.idPenghuni = idPenghuni;
    }

    public String getNama() {
        return nama;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNik() {
        return nik;
    }

    public void setNik(String nik) {
        this.nik = nik;
    }

    public String getNoHP() {
        return noHP;
    }

    public void setNoHP(String noHP) {
        this.noHP = noHP;
    }

    public String getAlamat() {
        return alamat;
    }

    public void setAlamat(String alamat) {
        this.alamat = alamat;
    }
}
