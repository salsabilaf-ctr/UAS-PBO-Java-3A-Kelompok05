package com.kosmate.service;

import model.Kamar;

public class PerhitunganBiayaService {

    private static final double TARIF_UTILITY_BULANAN = 100000;
    private static final double TARIF_WIFI_BULANAN = 50000;

    public double hitungBiayaSewa(
            Kamar kamar, int jumlah, boolean bulanan) {

        if (kamar == null || jumlah <= 0) {
            throw new IllegalArgumentException(
                    "Data kamar dan jumlah periode harus valid.");
        }

        return kamar.hitungSewa(jumlah, bulanan);
    }

    public double hitungBiayaUtility(int jumlah, boolean bulanan) {
        validasiJumlah(jumlah);

        if (bulanan) {
            return TARIF_UTILITY_BULANAN * jumlah;
        }

        return (TARIF_UTILITY_BULANAN / 30.0) * jumlah;
    }

    // PERHITUNGAN WIFI LAMA
    // Dipertahankan agar pemanggilan kode lama tetap kompatibel.
    public double hitungBiayaWifi(int jumlah, boolean bulanan) {
        return hitungBiayaWifi(jumlah, bulanan, true);
    }

    // PERHITUNGAN WIFI BERDASARKAN PILIHAN RESERVASI
    public double hitungBiayaWifi(
            int jumlah, boolean bulanan, boolean menggunakanWifi) {

        validasiJumlah(jumlah);

        if (!menggunakanWifi) {
            return 0;
        }

        if (bulanan) {
            return TARIF_WIFI_BULANAN * jumlah;
        }

        return (TARIF_WIFI_BULANAN / 30.0) * jumlah;
    }

    // PERHITUNGAN TOTAL TAGIHAN LAMA
    public double hitungTotalTagihan(
            Kamar kamar, int jumlah, boolean bulanan) {

        return hitungTotalTagihan(
                kamar, jumlah, bulanan, true);
    }

    // PERHITUNGAN TOTAL TAGIHAN DENGAN PILIHAN WIFI
    public double hitungTotalTagihan(
            Kamar kamar,
            int jumlah,
            boolean bulanan,
            boolean menggunakanWifi) {

        double biayaSewa = hitungBiayaSewa(
                kamar, jumlah, bulanan);

        double biayaUtility = hitungBiayaUtility(
                jumlah, bulanan);

        double biayaWifi = hitungBiayaWifi(
                jumlah, bulanan, menggunakanWifi);

        return biayaSewa + biayaUtility + biayaWifi;
    }

    private void validasiJumlah(int jumlah) {
        if (jumlah <= 0) {
            throw new IllegalArgumentException(
                    "Jumlah periode harus lebih dari 0.");
        }
    }
}