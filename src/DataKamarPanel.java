package com.kosmate.ui;

import com.kosmate.dao.KamarDAO;
import model.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class DataKamarPanel extends JPanel {

    private final KamarDAO kamarDAO = new KamarDAO();

    private JTable tabelKamar;
    private DefaultTableModel modelTabel;

    private JTextField txtNomor;
    private JTextField txtHarian;
    private JTextField txtBulanan;

    private JComboBox<String> cmbJenis;
    private JComboBox<String> cmbStatus;

    private int idKamarDipilih = -1;

    public DataKamarPanel() {
        setLayout(new BorderLayout(15, 15));
        setBackground(new Color(245, 247, 250));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        buatForm();
        buatTabel();
        tampilkanDataKamar();
    }

    private void buatForm() {
        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBackground(Color.WHITE);
        panelForm.setBorder(BorderFactory.createTitledBorder("Form Data Kamar"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtNomor = new JTextField(15);
        txtHarian = new JTextField(15);
        txtBulanan = new JTextField(15);

        cmbJenis = new JComboBox<>(new String[] {
                "AC", "NON_AC", "ENSUITE"
        });

        cmbStatus = new JComboBox<>(new String[] {
                "KOSONG", "TERISI"
        });

        tambahForm(panelForm, gbc, 0, "Nomor Kamar", txtNomor);
        tambahForm(panelForm, gbc, 1, "Jenis Kamar", cmbJenis);
        tambahForm(panelForm, gbc, 2, "Tarif Harian", txtHarian);
        tambahForm(panelForm, gbc, 3, "Tarif Bulanan", txtBulanan);
        tambahForm(panelForm, gbc, 4, "Status Kamar", cmbStatus);

        JPanel panelTombol = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelTombol.setBackground(Color.WHITE);

        JButton btnTambah = new JButton("Tambah");
        JButton btnUbah = new JButton("Ubah");
        JButton btnHapus = new JButton("Hapus");
        JButton btnReset = new JButton("Reset");

        panelTombol.add(btnTambah);
        panelTombol.add(btnUbah);
        panelTombol.add(btnHapus);
        panelTombol.add(btnReset);

        gbc.gridx = 0;
        gbc.gridy = 5;
        gbc.gridwidth = 2;
        panelForm.add(panelTombol, gbc);

        btnTambah.addActionListener(e -> tambahKamar());
        btnUbah.addActionListener(e -> ubahKamar());
        btnHapus.addActionListener(e -> hapusKamar());
        btnReset.addActionListener(e -> resetForm());

        add(panelForm, BorderLayout.NORTH);
    }

    private void tambahForm(JPanel panel, GridBagConstraints gbc,
            int baris, String label, JComponent input) {

        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = baris;
        panel.add(new JLabel(label), gbc);

        gbc.gridx = 1;
        panel.add(input, gbc);
    }

    private void buatTabel() {
        String[] kolom = {
                "ID", "Nomor Kamar", "Jenis",
                "Tarif Harian", "Tarif Bulanan", "Status"
        };

        modelTabel = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelKamar = new JTable(modelTabel);
        tabelKamar.setRowHeight(28);
        tabelKamar.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        tabelKamar.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()
                    && tabelKamar.getSelectedRow() != -1) {
                isiFormDariTabel();
            }
        });

        JScrollPane scrollPane = new JScrollPane(tabelKamar);
        scrollPane.setBorder(
                BorderFactory.createTitledBorder("Daftar Data Kamar"));

        add(scrollPane, BorderLayout.CENTER);
    }

    private void tampilkanDataKamar() {
        modelTabel.setRowCount(0);

        List<Kamar> daftarKamar = kamarDAO.getAllKamar();

        for (Kamar kamar : daftarKamar) {
            modelTabel.addRow(new Object[] {
                    kamar.getIdKamar(),
                    kamar.getNomorKamar(),
                    kamar.getJenisKamar(),
                    kamar.getTarifHarian(),
                    kamar.getTarifBulanan(),
                    kamar.getStatusKamar()
            });
        }
    }

    private Kamar buatObjekKamar(int id) {
        String nomor = txtNomor.getText().trim();
        String jenis = (String) cmbJenis.getSelectedItem();

        double harian = Double.parseDouble(
                txtHarian.getText().trim());

        double bulanan = Double.parseDouble(
                txtBulanan.getText().trim());

        switch (jenis) {
            case "AC":
                return new KamarAC(id, nomor, harian, bulanan);

            case "NON_AC":
                return new KamarNonAC(id, nomor, harian, bulanan);

            case "ENSUITE":
                return new KamarEnsuite(id, nomor, harian, bulanan);

            default:
                throw new IllegalArgumentException(
                        "Jenis kamar tidak valid.");
        }
    }

    private void tambahKamar() {
        try {
            if (!validasiForm()) {
                return;
            }

            Kamar kamar = buatObjekKamar(0);

            boolean berhasil = kamarDAO.tambahKamar(
                    kamar, kamar.getJenisKamar());

            if (berhasil) {
                JOptionPane.showMessageDialog(
                        this, "Data kamar berhasil ditambahkan!");
                tampilkanDataKamar();
                resetForm();
            } else {
                JOptionPane.showMessageDialog(
                        this, "Gagal menambahkan data kamar.");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    this, "Tarif harus berupa angka.");
        }
    }

    private void ubahKamar() {
        try {
            if (idKamarDipilih == -1) {
                JOptionPane.showMessageDialog(
                        this, "Pilih kamar dari tabel terlebih dahulu.");
                return;
            }

            if (!validasiForm()) {
                return;
            }

            Kamar kamar = buatObjekKamar(idKamarDipilih);
            kamar.setStatusKamar(
                    (String) cmbStatus.getSelectedItem());

            boolean berhasil = kamarDAO.updateKamar(
                    kamar, kamar.getJenisKamar());

            if (berhasil) {
                JOptionPane.showMessageDialog(
                        this, "Data kamar berhasil diubah!");
                tampilkanDataKamar();
                resetForm();
            } else {
                JOptionPane.showMessageDialog(
                        this, "Gagal mengubah data kamar.");
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(
                    this, "Tarif harus berupa angka.");
        }
    }

    private void hapusKamar() {
        if (idKamarDipilih == -1) {
            JOptionPane.showMessageDialog(
                    this, "Pilih kamar yang ingin dihapus.");
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
                this,
                "Yakin ingin menghapus kamar ini?",
                "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION);

        if (konfirmasi == JOptionPane.YES_OPTION) {
            boolean berhasil = kamarDAO.hapusKamar(idKamarDipilih);

            if (berhasil) {
                JOptionPane.showMessageDialog(
                        this, "Data kamar berhasil dihapus!");
                tampilkanDataKamar();
                resetForm();
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Gagal menghapus kamar. Kamar mungkin sudah "
                                + "memiliki riwayat reservasi.");
            }
        }
    }

    private boolean validasiForm() {
        if (txtNomor.getText().trim().isEmpty()
                || txtHarian.getText().trim().isEmpty()
                || txtBulanan.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this, "Semua data harus diisi.");
            return false;
        }

        double harian = Double.parseDouble(
                txtHarian.getText().trim());

        double bulanan = Double.parseDouble(
                txtBulanan.getText().trim());

        if (harian <= 0 || bulanan <= 0) {
            JOptionPane.showMessageDialog(
                    this, "Tarif harus lebih dari nol.");
            return false;
        }

        return true;
    }

    private void isiFormDariTabel() {
        int baris = tabelKamar.getSelectedRow();

        idKamarDipilih = Integer.parseInt(
                modelTabel.getValueAt(baris, 0).toString());

        txtNomor.setText(
                modelTabel.getValueAt(baris, 1).toString());

        cmbJenis.setSelectedItem(
                modelTabel.getValueAt(baris, 2).toString());

        txtHarian.setText(
                modelTabel.getValueAt(baris, 3).toString());

        txtBulanan.setText(
                modelTabel.getValueAt(baris, 4).toString());

        cmbStatus.setSelectedItem(
                modelTabel.getValueAt(baris, 5).toString());
    }

    private void resetForm() {
        idKamarDipilih = -1;

        txtNomor.setText("");
        txtHarian.setText("");
        txtBulanan.setText("");

        cmbJenis.setSelectedIndex(0);
        cmbStatus.setSelectedItem("KOSONG");

        tabelKamar.clearSelection();
    }
}