package model;

public class KamarAC extends Kamar {

    public KamarAC(int idKamar, String nomorKamar,
            double tarifHarian, double tarifBulanan) {

        super(idKamar, nomorKamar, tarifHarian, tarifBulanan);
    }

    @Override
    public double hitungSewa(int jumlah, boolean bulanan) {

        if (bulanan) {
            return getTarifBulanan() * jumlah;
        } else {
            return getTarifHarian() * jumlah;
        }
    }

    @Override
    public String getJenisKamar() {
        return "AC";
    }
}