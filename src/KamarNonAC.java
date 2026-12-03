package model;

public class KamarNonAC extends Kamar {

    public KamarNonAC(int idKamar, String nomorKamar,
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
        return "NON_AC";
    }
}
