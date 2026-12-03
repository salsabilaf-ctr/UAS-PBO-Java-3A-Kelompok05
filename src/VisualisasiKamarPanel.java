package com.kosmate.ui;

import com.kosmate.dao.KamarDAO;
import com.kosmate.dao.ReservasiDAO;

import model.Kamar;
import model.Reservasi;

import javax.swing.*;
import javax.swing.border.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;

import java.awt.*;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class VisualisasiKamarPanel extends JPanel {

        // DAO
        private final KamarDAO kamarDAO = new KamarDAO();
        private final ReservasiDAO reservasiDAO = new ReservasiDAO();

        // PANEL
        private JPanel panelAtas;
        private JPanel panelKartu;

        // INPUT FILTER
        private JTextField txtCari;
        private JComboBox<String> cbStatus;
        private JComboBox<String> cbJenis;

        // LABEL STATISTIK
        private JLabel lblKosong;
        private JLabel lblBooking;
        private JLabel lblTerisi;
        private JLabel lblTotal;

        // DATA
        private List<Kamar> daftarKamar = new ArrayList<>();
        private List<Reservasi> daftarReservasi = new ArrayList<>();

        // WARNA
        private final Color BACKGROUND = new Color(247, 246, 242);
        private final Color WHITE = Color.WHITE;
        private final Color TEXT = new Color(48, 48, 48);
        private final Color SECONDARY = new Color(120, 120, 120);

        private final Color GREEN = new Color(229, 242, 232);
        private final Color GREEN_TEXT = new Color(70, 145, 100);

        private final Color YELLOW = new Color(250, 241, 215);
        private final Color YELLOW_TEXT = new Color(195, 148, 45);

        private final Color RED = new Color(248, 230, 227);
        private final Color RED_TEXT = new Color(195, 90, 85);

        private final Color NAVY = new Color(25, 42, 86);

        // =========================
        // CONSTRUCTOR
        // =========================

        public VisualisasiKamarPanel() {

                setLayout(new BorderLayout(12, 12));
                setBackground(BACKGROUND);

                setBorder(BorderFactory.createEmptyBorder(
                                15, 15, 15, 15));

                // PANEL BAGIAN ATAS
                panelAtas = new JPanel();

                panelAtas.setLayout(
                                new BoxLayout(panelAtas, BoxLayout.Y_AXIS));

                panelAtas.setOpaque(false);

                buatHeader();
                buatStatistik();
                buatFilter();

                JPanel wadahAtas = new JPanel(new BorderLayout());
                wadahAtas.setOpaque(false);
                wadahAtas.add(panelAtas, BorderLayout.CENTER);

                add(wadahAtas, BorderLayout.NORTH);

                // AREA KARTU
                buatAreaKartu();

                // MUAT DATA
                muatKamar();
        }

        // =========================
        // HEADER
        // =========================

        private void buatHeader() {

                JLabel judul = new JLabel(
                                "Visualisasi Ketersediaan Kamar");

                judul.setFont(new Font(
                                "SansSerif", Font.BOLD, 23));

                judul.setForeground(TEXT);

                JLabel deskripsi = new JLabel(
                                "Pantau status seluruh kamar kos secara visual.");

                deskripsi.setFont(new Font(
                                "SansSerif", Font.PLAIN, 12));

                deskripsi.setForeground(SECONDARY);

                JButton btnRefresh = new JButton("Refresh");

                btnRefresh.setFocusPainted(false);
                btnRefresh.setCursor(
                                new Cursor(Cursor.HAND_CURSOR));

                btnRefresh.addActionListener(e -> muatKamar());

                JPanel teks = new JPanel();

                teks.setLayout(
                                new BoxLayout(teks, BoxLayout.Y_AXIS));

                teks.setOpaque(false);

                teks.add(judul);
                teks.add(Box.createVerticalStrut(5));
                teks.add(deskripsi);

                JPanel header = new JPanel(new BorderLayout());

                header.setOpaque(false);
                header.setBorder(
                                BorderFactory.createEmptyBorder(0, 0, 12, 0));

                header.add(teks, BorderLayout.WEST);
                header.add(btnRefresh, BorderLayout.EAST);

                panelAtas.add(header);
        }

        // =========================
        // STATISTIK
        // =========================

        private void buatStatistik() {

                lblKosong = new JLabel("0");
                lblBooking = new JLabel("0");
                lblTerisi = new JLabel("0");
                lblTotal = new JLabel("0");

                JPanel statistik = new JPanel(
                                new GridLayout(1, 3, 18, 18));

                statistik.setOpaque(false);

                statistik.add(buatStatistikCard(
                                "Kamar Kosong", lblKosong,
                                GREEN_TEXT, GREEN));

                statistik.add(buatStatistikCard(
                                "Dibooking", lblBooking,
                                YELLOW_TEXT, YELLOW));

                statistik.add(buatStatistikCard(
                                "Kamar Terisi", lblTerisi,
                                RED_TEXT, RED));

                JPanel wrapper = new JPanel(new BorderLayout());

                wrapper.setOpaque(false);
                wrapper.setBorder(
                                BorderFactory.createEmptyBorder(5, 0, 12, 0));

                wrapper.add(statistik, BorderLayout.CENTER);

                panelAtas.add(wrapper);
        }

        private JPanel buatStatistikCard(
                        String judul,
                        JLabel nilai,
                        Color warna,
                        Color background) {

                JPanel card = new JPanel();

                card.setLayout(
                                new BoxLayout(card, BoxLayout.Y_AXIS));

                card.setBackground(background);

                card.setBorder(
                                BorderFactory.createEmptyBorder(
                                                10, 12, 10, 12));

                JLabel label = new JLabel(judul);

                label.setFont(new Font(
                                "SansSerif", Font.PLAIN, 11));

                label.setForeground(warna);

                nilai.setFont(new Font(
                                "SansSerif", Font.BOLD, 23));

                nilai.setForeground(warna);

                card.add(label);
                card.add(Box.createVerticalStrut(5));
                card.add(nilai);

                return card;
        }

        // =========================
        // SEARCH DAN FILTER
        // =========================

        private void buatFilter() {

                txtCari = new JTextField(18);

                cbStatus = new JComboBox<>(new String[] {
                                "Semua Status",
                                "KOSONG",
                                "DIBOOKING",
                                "TERISI"
                });

                cbJenis = new JComboBox<>(new String[] {
                                "Semua Jenis",
                                "AC",
                                "NON_AC",
                                "ENSUITE"
                });

                txtCari.setPreferredSize(
                                new Dimension(190, 32));

                cbStatus.setPreferredSize(
                                new Dimension(135, 32));

                cbJenis.setPreferredSize(
                                new Dimension(135, 32));

                JPanel filter = new JPanel(
                                new FlowLayout(FlowLayout.LEFT, 8, 5));

                filter.setOpaque(false);

                filter.add(new JLabel("Cari Kamar:"));
                filter.add(txtCari);

                filter.add(new JLabel("Status:"));
                filter.add(cbStatus);

                filter.add(new JLabel("Jenis:"));
                filter.add(cbJenis);

                txtCari.getDocument().addDocumentListener(
                                new DocumentListener() {

                                        @Override
                                        public void insertUpdate(DocumentEvent e) {
                                                tampilkanKartu();
                                        }

                                        @Override
                                        public void removeUpdate(DocumentEvent e) {
                                                tampilkanKartu();
                                        }

                                        @Override
                                        public void changedUpdate(DocumentEvent e) {
                                                tampilkanKartu();
                                        }
                                });

                cbStatus.addActionListener(
                                e -> tampilkanKartu());

                cbJenis.addActionListener(
                                e -> tampilkanKartu());

                JPanel wrapper = new JPanel(new BorderLayout());

                wrapper.setOpaque(false);

                wrapper.setBorder(
                                BorderFactory.createEmptyBorder(0, 0, 8, 0));

                wrapper.add(filter, BorderLayout.WEST);

                panelAtas.add(wrapper);
        }

        // =========================
        // AREA KARTU
        // =========================

        private void buatAreaKartu() {

                panelKartu = new PanelKartuScrollable();

                panelKartu.setLayout(
                                new GridLayout(0, 3, 10, 10));

                panelKartu.setBackground(BACKGROUND);

                panelKartu.setBorder(
                                BorderFactory.createEmptyBorder(3, 0, 10, 0));

                JScrollPane scrollPane = new JScrollPane(panelKartu);

                scrollPane.setBorder(null);

                scrollPane.getViewport().setBackground(BACKGROUND);

                scrollPane.setVerticalScrollBarPolicy(
                                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

                scrollPane.setHorizontalScrollBarPolicy(
                                JScrollPane.HORIZONTAL_SCROLLBAR_AS_NEEDED);

                scrollPane.getVerticalScrollBar().setUnitIncrement(20);

                add(scrollPane, BorderLayout.CENTER);
        }

        // =========================
        // MEMUAT DATA DATABASE
        // =========================

        private void muatKamar() {

                daftarKamar = kamarDAO.getAllKamar();

                daftarReservasi = reservasiDAO.getAllReservasi();

                hitungStatistik();

                tampilkanKartu();
        }

        // =========================
        // MENCARI RESERVASI AKTIF
        // =========================

        private Reservasi cariReservasiAktif(String nomorKamar) {

                if (daftarReservasi == null) {
                        return null;
                }

                for (Reservasi reservasi : daftarReservasi) {

                        if (reservasi.getKamar() == null) {
                                continue;
                        }

                        String nomorReservasi = reservasi.getKamar().getNomorKamar();

                        String status = normalisasiStatus(
                                        reservasi.getStatusReservasi());

                        boolean kamarSesuai = nomorKamar.equalsIgnoreCase(nomorReservasi);

                        boolean aktif = status.equals("DIBOOKING")
                                        || status.equals("CHECK_IN")
                                        || status.equals("TERISI");

                        if (kamarSesuai && aktif) {
                                return reservasi;
                        }
                }

                return null;
        }

        // =========================
        // MENENTUKAN STATUS KARTU
        // =========================

        private String getStatusTampilan(Reservasi reservasi) {

                if (reservasi == null) {
                        return "KOSONG";
                }

                String status = normalisasiStatus(
                                reservasi.getStatusReservasi());

                if (status.equals("DIBOOKING")) {
                        return "DIBOOKING";
                }

                if (status.equals("CHECK_IN")
                                || status.equals("TERISI")) {
                        return "TERISI";
                }

                return "KOSONG";
        }

        // =========================
        // STATISTIK KAMAR
        // =========================

        private void hitungStatistik() {

                int kosong = 0;
                int booking = 0;
                int terisi = 0;

                for (Kamar kamar : daftarKamar) {

                        Reservasi reservasi = cariReservasiAktif(kamar.getNomorKamar());

                        String status = getStatusTampilan(reservasi);

                        switch (status) {

                                case "KOSONG":
                                        kosong++;
                                        break;

                                case "DIBOOKING":
                                        booking++;
                                        break;

                                case "TERISI":
                                        terisi++;
                                        break;
                        }
                }

                lblKosong.setText(String.valueOf(kosong));
                lblBooking.setText(String.valueOf(booking));
                lblTerisi.setText(String.valueOf(terisi));
                lblTotal.setText(String.valueOf(daftarKamar.size()));
        }

        // =========================
        // MENAMPILKAN KARTU
        // =========================

        private void tampilkanKartu() {

                if (panelKartu == null || daftarKamar == null) {
                        return;
                }

                panelKartu.removeAll();

                panelKartu.setLayout(
                                new GridLayout(0, 3, 10, 10));

                String keyword = txtCari == null
                                ? ""
                                : txtCari.getText().trim().toLowerCase();

                String filterStatus = cbStatus == null
                                ? "Semua Status"
                                : cbStatus.getSelectedItem().toString();

                String filterJenis = cbJenis == null
                                ? "Semua Jenis"
                                : cbJenis.getSelectedItem().toString();

                int jumlahDitampilkan = 0;

                for (Kamar kamar : daftarKamar) {

                        String nomor = kamar.getNomorKamar();
                        String jenis = kamar.getJenisKamar();

                        Reservasi reservasi = cariReservasiAktif(nomor);

                        String status = getStatusTampilan(reservasi);

                        String nama = "-";

                        if (reservasi != null
                                        && reservasi.getPenghuni() != null) {

                                nama = reservasi.getPenghuni().getNama();
                        }

                        // FILTER NOMOR KAMAR ATAU NAMA
                        if (!nomor.toLowerCase().contains(keyword)
                                        && !nama.toLowerCase().contains(keyword)) {
                                continue;
                        }

                        // FILTER STATUS
                        if (!filterStatus.equals("Semua Status")
                                        && !status.equals(filterStatus)) {
                                continue;
                        }

                        // FILTER JENIS
                        if (!filterJenis.equals("Semua Jenis")
                                        && !jenis.equalsIgnoreCase(filterJenis)) {
                                continue;
                        }

                        panelKartu.add(
                                        buatKartuKamar(kamar, reservasi, status));

                        jumlahDitampilkan++;
                }

                if (jumlahDitampilkan == 0) {

                        panelKartu.setLayout(new BorderLayout());

                        JLabel tidakAda = new JLabel(
                                        "Kamar tidak ditemukan",
                                        SwingConstants.CENTER);

                        tidakAda.setFont(new Font(
                                        "SansSerif", Font.BOLD, 15));

                        tidakAda.setForeground(SECONDARY);

                        panelKartu.add(
                                        tidakAda, BorderLayout.NORTH);
                }

                panelKartu.revalidate();
                panelKartu.repaint();
        }

        // =========================
        // KARTU KAMAR
        // =========================

        private JPanel buatKartuKamar(
                        Kamar kamar,
                        Reservasi reservasi,
                        String status) {

                Color warnaKartu;
                Color warnaStatus;

                switch (status) {

                        case "KOSONG":
                                warnaKartu = GREEN;
                                warnaStatus = GREEN_TEXT;
                                break;

                        case "DIBOOKING":
                                warnaKartu = YELLOW;
                                warnaStatus = YELLOW_TEXT;
                                break;

                        case "TERISI":
                                warnaKartu = RED;
                                warnaStatus = RED_TEXT;
                                break;

                        default:
                                warnaKartu = new Color(238, 238, 238);
                                warnaStatus = SECONDARY;
                                break;
                }

                JPanel card = new JPanel();

                card.setLayout(
                                new BoxLayout(card, BoxLayout.Y_AXIS));

                card.setBackground(warnaKartu);
                card.setOpaque(true);

                card.setBorder(
                                BorderFactory.createEmptyBorder(
                                                10, 13, 10, 13));

                // NOMOR KAMAR
                JLabel nomor = new JLabel(
                                "Kamar " + kamar.getNomorKamar());

                nomor.setFont(new Font(
                                "SansSerif", Font.BOLD, 16));

                nomor.setForeground(TEXT);

                // STATUS
                JLabel statusLabel = new JLabel(status);

                statusLabel.setFont(new Font(
                                "SansSerif", Font.BOLD, 10));

                statusLabel.setForeground(warnaStatus);

                // JENIS KAMAR
                JLabel jenis = new JLabel(
                                kamar.getJenisKamar());

                jenis.setFont(new Font(
                                "SansSerif", Font.PLAIN, 11));

                jenis.setForeground(TEXT);

                // NAMA PENGHUNI / PEMESAN
                String nama = "-";

                if (reservasi != null
                                && reservasi.getPenghuni() != null) {

                        nama = reservasi.getPenghuni().getNama();
                }

                JLabel namaLabel = new JLabel(nama);

                namaLabel.setFont(new Font(
                                "SansSerif", Font.BOLD, 13));

                namaLabel.setForeground(TEXT);

                // TANGGAL
                String tanggalMasuk = "-";
                String tanggalKeluar = "-";

                if (reservasi != null) {

                        tanggalMasuk = formatTanggal(
                                        reservasi.getTanggalMulai());

                        tanggalKeluar = formatTanggal(
                                        reservasi.getTanggalSelesai());
                }

                JLabel masuk = new JLabel(
                                "Masuk: " + tanggalMasuk);

                JLabel keluar = new JLabel(
                                "Keluar: " + tanggalKeluar);

                masuk.setFont(new Font(
                                "SansSerif", Font.PLAIN, 10));

                keluar.setFont(new Font(
                                "SansSerif", Font.PLAIN, 10));

                masuk.setForeground(SECONDARY);
                keluar.setForeground(SECONDARY);

                // SUSUNAN KARTU
                card.add(nomor);
                card.add(Box.createVerticalStrut(3));

                card.add(statusLabel);
                card.add(Box.createVerticalStrut(3));

                card.add(jenis);
                card.add(Box.createVerticalStrut(5));

                card.add(namaLabel);
                card.add(Box.createVerticalGlue());

                card.add(masuk);
                card.add(Box.createVerticalStrut(2));
                card.add(keluar);

                return card;
        }

        // =========================
        // FORMAT TANGGAL
        // =========================

        private String formatTanggal(Object tanggal) {

                if (tanggal == null) {
                        return "-";
                }

                if (tanggal instanceof LocalDate) {
                        return ((LocalDate) tanggal).format(
                                        DateTimeFormatter.ofPattern(
                                                        "dd MMM yyyy",
                                                        new Locale("id", "ID")));
                }

                if (tanggal instanceof LocalDateTime) {
                        return ((LocalDateTime) tanggal).format(
                                        DateTimeFormatter.ofPattern(
                                                        "dd MMM yyyy",
                                                        new Locale("id", "ID")));
                }

                if (tanggal instanceof java.sql.Date) {
                        return new SimpleDateFormat(
                                        "dd MMM yyyy",
                                        new Locale("id", "ID"))
                                        .format((java.sql.Date) tanggal);
                }

                if (tanggal instanceof Date) {
                        return new SimpleDateFormat(
                                        "dd MMM yyyy",
                                        new Locale("id", "ID"))
                                        .format((Date) tanggal);
                }

                return tanggal.toString();
        }

        // =========================
        // NORMALISASI STATUS
        // =========================

        private String normalisasiStatus(String status) {

                if (status == null) {
                        return "";
                }

                return status.trim().toUpperCase(Locale.ROOT);
        }

        private class PanelKartuScrollable extends JPanel
                        implements Scrollable {

                @Override
                public Dimension getPreferredScrollableViewportSize() {
                        return new Dimension(800, 400);
                }

                @Override
                public int getScrollableUnitIncrement(
                                Rectangle visibleRect,
                                int orientation,
                                int direction) {
                        return 20;
                }

                @Override
                public int getScrollableBlockIncrement(
                                Rectangle visibleRect,
                                int orientation,
                                int direction) {
                        return 100;
                }

                @Override
                public boolean getScrollableTracksViewportWidth() {
                        return true;
                }

                @Override
                public boolean getScrollableTracksViewportHeight() {
                        return false;
                }
        }
}