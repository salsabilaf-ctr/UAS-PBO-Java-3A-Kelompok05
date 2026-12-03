package com.kosmate.ui;

import com.kosmate.dao.TagihanDAO;
import model.Tagihan;
import model.Reservasi;
import model.Penghuni;
import model.Kamar;
import com.kosmate.service.LaporanService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class DataLaporanPanel extends JPanel {

    private final LaporanService laporanService = new LaporanService();
    private final TagihanDAO tagihanDAO = new TagihanDAO();

    private final NumberFormat rupiah = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));

    private JLabel lblPendapatan;
    private JLabel lblTotalTagihan;
    private JLabel lblSisaTagihan;
    private JLabel lblTerlambat;

    private JTable tabelBelumLunas;
    private JTable tabelTerlambat;

    private DefaultTableModel modelBelumLunas;
    private DefaultTableModel modelTerlambat;

    public DataLaporanPanel() {
        setLayout(new BorderLayout(15, 15));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        buatRingkasan();
        buatTabel();

        muatDataLaporan();
    }

    private void buatRingkasan() {
        JPanel panelRingkasan = new JPanel(new GridLayout(1, 4, 12, 12));
        panelRingkasan.setBackground(Color.WHITE);

        lblPendapatan = new JLabel("Rp0");
        lblTotalTagihan = new JLabel("Rp0");
        lblSisaTagihan = new JLabel("Rp0");
        lblTerlambat = new JLabel("0");

        panelRingkasan.add(
                buatKartu("Total Pendapatan", lblPendapatan));
        panelRingkasan.add(
                buatKartu("Total Tagihan", lblTotalTagihan));
        panelRingkasan.add(
                buatKartu("Sisa Tagihan", lblSisaTagihan));
        panelRingkasan.add(
                buatKartu("Tagihan Terlambat", lblTerlambat));

        JButton btnRefresh = new JButton("Refresh Laporan");
        btnRefresh.addActionListener(e -> muatDataLaporan());

        JPanel panelAtas = new JPanel(new BorderLayout(10, 10));
        panelAtas.setBackground(Color.WHITE);
        panelAtas.add(panelRingkasan, BorderLayout.CENTER);
        panelAtas.add(btnRefresh, BorderLayout.SOUTH);

        add(panelAtas, BorderLayout.NORTH);
    }

    private JPanel buatKartu(String judul, JLabel nilai) {
        JPanel kartu = new JPanel(new BorderLayout(5, 10));
        kartu.setBackground(new Color(240, 244, 250));
        kartu.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 225, 235)),
                BorderFactory.createEmptyBorder(15, 12, 15, 12)));

        JLabel lblJudul = new JLabel(judul);
        lblJudul.setFont(new Font("Arial", Font.PLAIN, 13));

        nilai.setFont(new Font("Arial", Font.BOLD, 18));
        nilai.setForeground(new Color(25, 45, 85));

        kartu.add(lblJudul, BorderLayout.NORTH);
        kartu.add(nilai, BorderLayout.CENTER);

        return kartu;
    }

    private void buatTabel() {
        String[] kolom = {
                "ID Tagihan",
                "Penghuni",
                "Kamar",
                "Jatuh Tempo",
                "Total Tagihan",
                "Sudah Dibayar",
                "Sisa Tagihan",
                "Status"
        };

        modelBelumLunas = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        modelTerlambat = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelBelumLunas = new JTable(modelBelumLunas);
        tabelTerlambat = new JTable(modelTerlambat);

        tabelBelumLunas.setRowHeight(25);
        tabelTerlambat.setRowHeight(25);

        JTabbedPane tabbedPane = new JTabbedPane();

        tabbedPane.addTab("Semua Tagihan Belum Lunas",
                new JScrollPane(tabelBelumLunas));

        tabbedPane.addTab("Tagihan Terlambat",
                new JScrollPane(tabelTerlambat));

        add(tabbedPane, BorderLayout.CENTER);
    }

    private void muatDataLaporan() {
        modelBelumLunas.setRowCount(0);
        modelTerlambat.setRowCount(0);

        lblPendapatan.setText(
                rupiah.format(laporanService.hitungTotalPendapatan()));

        lblTotalTagihan.setText(
                rupiah.format(laporanService.hitungTotalTagihan()));

        lblSisaTagihan.setText(
                rupiah.format(laporanService.hitungTotalSisaTagihan()));

        List<Tagihan> daftarBelumLunas = laporanService.getTagihanBelumLunas();

        List<Tagihan> daftarTerlambat = laporanService.getTagihanTerlambat();

        for (Tagihan tagihan : daftarBelumLunas) {
            tambahBaris(modelBelumLunas, tagihan);
        }

        for (Tagihan tagihan : daftarTerlambat) {
            tambahBaris(modelTerlambat, tagihan);
        }

        lblTerlambat.setText(
                String.valueOf(daftarTerlambat.size()));
    }

    private void tambahBaris(DefaultTableModel model, Tagihan tagihan) {
        double total = tagihan.hitungTotalTagihan();
        double sisa = laporanService.hitungSisaTagihan(tagihan);
        double dibayar = total - sisa;

        String namaPenghuni = "-";
        String nomorKamar = "-";

        Reservasi reservasi = tagihan.getReservasi();

        if (reservasi != null) {
            Penghuni penghuni = reservasi.getPenghuni();
            Kamar kamar = reservasi.getKamar();

            if (penghuni != null) {
                namaPenghuni = penghuni.getNama();
            }

            if (kamar != null) {
                nomorKamar = kamar.getNomorKamar();
            }
        }

        model.addRow(new Object[] {
                tagihan.getIdTagihan(),
                namaPenghuni,
                nomorKamar,
                tagihan.getTanggalJatuhTempo(),
                rupiah.format(total),
                rupiah.format(dibayar),
                rupiah.format(sisa),
                laporanService.tentukanStatusTagihan(tagihan)
        });
    }
}
