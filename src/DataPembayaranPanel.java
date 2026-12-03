package com.kosmate.ui;

import com.kosmate.dao.PembayaranDAO;
import com.kosmate.dao.TagihanDAO;
import model.Pembayaran;
import model.Tagihan;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;
import java.util.HashMap;
import java.util.Map;

public class DataPembayaranPanel extends JPanel {

    private JComboBox<Tagihan> cmbTagihan;
    private JTextField txtTanggalBayar;
    private JTextField txtJumlahBayar;
    private JComboBox<String> cmbMetode;
    private JLabel lblSisaTagihan;

    private JTable tabelPembayaran;
    private DefaultTableModel modelTabel;

    private final PembayaranDAO pembayaranDAO = new PembayaranDAO();
    private final TagihanDAO tagihanDAO = new TagihanDAO();

    private final NumberFormat formatRupiah = NumberFormat.getCurrencyInstance(new Locale("id", "ID"));

    public DataPembayaranPanel() {
        setLayout(new BorderLayout(10, 10));
        setBackground(Color.WHITE);
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        buatForm();
        buatTabel();

        muatPilihanTagihan();
        muatDataPembayaran();
    }

    private void buatForm() {
        JPanel panelForm = new JPanel(new GridLayout(5, 2, 10, 10));
        panelForm.setBackground(Color.WHITE);
        panelForm.setBorder(BorderFactory.createTitledBorder(
                "Form Pembayaran"));

        cmbTagihan = new JComboBox<>();
        txtTanggalBayar = new JTextField(LocalDate.now().toString());
        txtJumlahBayar = new JTextField();

        cmbMetode = new JComboBox<>(
                new String[] { "TUNAI", "TRANSFER", "QRIS" });

        lblSisaTagihan = new JLabel("Sisa tagihan: Rp0");

        panelForm.add(new JLabel("Pilih Tagihan"));
        panelForm.add(cmbTagihan);

        panelForm.add(new JLabel("Tanggal Bayar (YYYY-MM-DD)"));
        panelForm.add(txtTanggalBayar);

        panelForm.add(new JLabel("Jumlah Pembayaran"));
        panelForm.add(txtJumlahBayar);

        panelForm.add(new JLabel("Metode Pembayaran"));
        panelForm.add(cmbMetode);

        panelForm.add(new JLabel("Informasi Sisa Tagihan"));
        panelForm.add(lblSisaTagihan);

        add(panelForm, BorderLayout.NORTH);

        cmbTagihan.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(
                    JList<?> list, Object value, int index,
                    boolean isSelected, boolean cellHasFocus) {

                super.getListCellRendererComponent(
                        list, value, index, isSelected, cellHasFocus);

                if (value instanceof Tagihan tagihan) {
                    setText("Tagihan #" + tagihan.getIdTagihan());
                }

                return this;
            }
        });

        cmbTagihan.addActionListener(e -> tampilkanSisaTagihan());

        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelTombol.setBackground(Color.WHITE);

        JButton btnBayar = new JButton("Simpan Pembayaran");
        JButton btnReset = new JButton("Reset");

        btnBayar.addActionListener(e -> tambahPembayaran());
        btnReset.addActionListener(e -> resetForm());

        panelTombol.add(btnBayar);
        panelTombol.add(btnReset);

        JPanel panelAtas = new JPanel(new BorderLayout());
        panelAtas.setBackground(Color.WHITE);
        panelAtas.add(panelForm, BorderLayout.CENTER);
        panelAtas.add(panelTombol, BorderLayout.SOUTH);

        remove(panelForm);
        add(panelAtas, BorderLayout.NORTH);
    }

    private void buatTabel() {
        modelTabel = new DefaultTableModel(
                new String[] {
                        "ID Pembayaran",
                        "Nama Penghuni",
                        "ID Tagihan",
                        "Tanggal Bayar",
                        "Jumlah Bayar",
                        "Metode Pembayaran",
                        "Keterangan"
                }, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelPembayaran = new JTable(modelTabel);
        tabelPembayaran.setRowHeight(25);

        JScrollPane scrollPane = new JScrollPane(tabelPembayaran);

        JButton btnHapus = new JButton("Hapus Pembayaran");
        btnHapus.addActionListener(e -> hapusPembayaran());

        JPanel panelBawah = new JPanel(new BorderLayout());
        panelBawah.setBackground(Color.WHITE);
        panelBawah.add(btnHapus, BorderLayout.EAST);

        JPanel panelTabel = new JPanel(new BorderLayout(5, 5));
        panelTabel.setBackground(Color.WHITE);
        panelTabel.setBorder(BorderFactory.createTitledBorder(
                "Riwayat Pembayaran"));

        panelTabel.add(scrollPane, BorderLayout.CENTER);
        panelTabel.add(panelBawah, BorderLayout.SOUTH);

        add(panelTabel, BorderLayout.CENTER);
    }

    private void muatPilihanTagihan() {
        cmbTagihan.removeAllItems();

        List<Tagihan> daftarTagihan = tagihanDAO.getAllTagihan();
        List<Pembayaran> daftarPembayaran = pembayaranDAO.getAllPembayaran();

        for (Tagihan tagihan : daftarTagihan) {

            double total = tagihan.hitungTotalTagihan();
            double sudahDibayar = 0;

            for (Pembayaran pembayaran : daftarPembayaran) {
                if (pembayaran.getTagihan().getIdTagihan() == tagihan.getIdTagihan()) {

                    sudahDibayar += pembayaran.getJumlahBayar();
                }
            }

            if (total - sudahDibayar > 0) {
                cmbTagihan.addItem(tagihan);
            }
        }

        tampilkanSisaTagihan();
    }

    private void tampilkanSisaTagihan() {
        Tagihan tagihan = (Tagihan) cmbTagihan.getSelectedItem();

        if (tagihan == null) {
            lblSisaTagihan.setText(
                    "Tidak ada tagihan yang belum lunas");
            return;
        }

        double sudahDibayar = 0;

        for (Pembayaran pembayaran : pembayaranDAO.getAllPembayaran()) {
            if (pembayaran.getTagihan().getIdTagihan() == tagihan.getIdTagihan()) {

                sudahDibayar += pembayaran.getJumlahBayar();
            }
        }

        double sisa = tagihan.hitungTotalTagihan() - sudahDibayar;

        lblSisaTagihan.setText(formatRupiah.format(sisa));
    }

    private void muatDataPembayaran() {
        modelTabel.setRowCount(0);

        List<Pembayaran> daftarPembayaran = pembayaranDAO.getAllPembayaran();

        Map<Integer, Double> totalPembayaran = new HashMap<>();

        for (Pembayaran pembayaran : daftarPembayaran) {
            int idTagihan = pembayaran.getTagihan().getIdTagihan();

            totalPembayaran.put(
                    idTagihan,
                    totalPembayaran.getOrDefault(idTagihan, 0.0)
                            + pembayaran.getJumlahBayar());
        }

        for (Pembayaran pembayaran : daftarPembayaran) {

            Tagihan tagihan = pembayaran.getTagihan();

            String namaPenghuni = tagihan.getReservasi()
                    .getPenghuni().getNama();

            int idTagihan = tagihan.getIdTagihan();

            double totalTagihan = tagihan.hitungTotalTagihan();
            double sudahDibayar = totalPembayaran.getOrDefault(idTagihan, 0.0);

            String keterangan = sudahDibayar >= totalTagihan
                    ? "LUNAS"
                    : "CICIL";

            modelTabel.addRow(new Object[] {
                    pembayaran.getIdPembayaran(),
                    namaPenghuni,
                    idTagihan,
                    pembayaran.getTanggalBayar(),
                    formatRupiah.format(pembayaran.getJumlahBayar()),
                    pembayaran.getMetodePembayaran(),
                    keterangan
            });
        }
    }

    private void tambahPembayaran() {
        Tagihan tagihan = (Tagihan) cmbTagihan.getSelectedItem();

        if (tagihan == null) {
            JOptionPane.showMessageDialog(this,
                    "Tidak ada tagihan yang dapat dibayar!");
            return;
        }

        try {
            LocalDate tanggalBayar = LocalDate.parse(txtTanggalBayar.getText().trim());

            double jumlahBayar = Double.parseDouble(txtJumlahBayar.getText().trim());

            if (tanggalBayar.isAfter(LocalDate.now())) {
                JOptionPane.showMessageDialog(this,
                        "Tanggal pembayaran tidak boleh di masa depan!");
                return;
            }

            if (jumlahBayar <= 0) {
                JOptionPane.showMessageDialog(this,
                        "Jumlah pembayaran harus lebih dari 0!");
                return;
            }

            double sudahDibayar = 0;

            for (Pembayaran pembayaran : pembayaranDAO.getAllPembayaran()) {
                if (pembayaran.getTagihan().getIdTagihan() == tagihan.getIdTagihan()) {

                    sudahDibayar += pembayaran.getJumlahBayar();
                }
            }

            double sisa = tagihan.hitungTotalTagihan() - sudahDibayar;

            if (jumlahBayar > sisa) {
                JOptionPane.showMessageDialog(this,
                        "Pembayaran melebihi sisa tagihan!\n"
                                + "Sisa tagihan: "
                                + formatRupiah.format(sisa));
                return;
            }

            Pembayaran pembayaran = new Pembayaran(
                    0,
                    tagihan,
                    tanggalBayar,
                    jumlahBayar,
                    cmbMetode.getSelectedItem().toString());

            int konfirmasi = JOptionPane.showConfirmDialog(
                    this,
                    "Simpan pembayaran sebesar "
                            + formatRupiah.format(jumlahBayar) + "?",
                    "Konfirmasi Pembayaran",
                    JOptionPane.YES_NO_OPTION);

            if (konfirmasi == JOptionPane.YES_OPTION) {

                if (pembayaranDAO.tambahPembayaran(pembayaran)) {
                    JOptionPane.showMessageDialog(this,
                            "Pembayaran berhasil disimpan!");

                    resetForm();
                    muatDataPembayaran();
                    muatPilihanTagihan();

                } else {
                    JOptionPane.showMessageDialog(this,
                            "Gagal menyimpan pembayaran!");
                }
            }

        } catch (DateTimeParseException e) {
            JOptionPane.showMessageDialog(this,
                    "Format tanggal harus YYYY-MM-DD!");

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this,
                    "Jumlah pembayaran harus berupa angka!");
        }
    }

    private void hapusPembayaran() {
        int baris = tabelPembayaran.getSelectedRow();

        if (baris == -1) {
            JOptionPane.showMessageDialog(this,
                    "Pilih pembayaran yang ingin dihapus!");
            return;
        }

        int idPembayaran = Integer.parseInt(
                modelTabel.getValueAt(baris, 0).toString());

        int konfirmasi = JOptionPane.showConfirmDialog(
                this,
                "Yakin ingin menghapus pembayaran ini?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION);

        if (konfirmasi == JOptionPane.YES_OPTION) {

            if (pembayaranDAO.hapusPembayaran(idPembayaran)) {
                JOptionPane.showMessageDialog(this,
                        "Pembayaran berhasil dihapus!");

                muatDataPembayaran();
                muatPilihanTagihan();

            } else {
                JOptionPane.showMessageDialog(this,
                        "Gagal menghapus pembayaran!");
            }
        }
    }

    private void resetForm() {
        txtTanggalBayar.setText(LocalDate.now().toString());
        txtJumlahBayar.setText("");
        cmbMetode.setSelectedIndex(0);
        tampilkanSisaTagihan();
    }
}