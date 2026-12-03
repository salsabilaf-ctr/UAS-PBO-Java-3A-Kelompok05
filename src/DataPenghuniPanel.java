package com.kosmate.ui;

import com.kosmate.dao.PenghuniDAO;
import model.Penghuni;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class DataPenghuniPanel extends JPanel {

    private final PenghuniDAO penghuniDAO = new PenghuniDAO();

    private JTable tabelPenghuni;
    private DefaultTableModel modelTabel;

    private JTextField txtNama;
    private JTextField txtNIK;
    private JTextField txtNoHP;
    private JTextArea txtAlamat;

    private int idPenghuniDipilih = -1;

    public DataPenghuniPanel() {
        setLayout(new BorderLayout(15, 15));
        setBackground(new Color(245, 247, 250));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        buatForm();
        buatTabel();
        tampilkanDataPenghuni();
    }

    private void buatForm() {

        JPanel panelForm = new JPanel(new GridBagLayout());
        panelForm.setBackground(Color.WHITE);
        panelForm.setBorder(
                BorderFactory.createTitledBorder("Form Data Penghuni"));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(7, 10, 7, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        txtNama = new JTextField(20);
        txtNIK = new JTextField(20);
        txtNoHP = new JTextField(20);
        txtAlamat = new JTextArea(3, 20);
        txtAlamat.setLineWrap(true);
        txtAlamat.setWrapStyleWord(true);

        tambahForm(panelForm, gbc, 0, "Nama Lengkap", txtNama);
        tambahForm(panelForm, gbc, 1, "NIK", txtNIK);
        tambahForm(panelForm, gbc, 2, "Nomor HP", txtNoHP);
        tambahForm(
                panelForm, gbc, 3, "Alamat",
                new JScrollPane(txtAlamat));

        JPanel panelTombol = new JPanel(
                new FlowLayout(FlowLayout.LEFT));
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
        gbc.gridy = 4;
        gbc.gridwidth = 2;
        panelForm.add(panelTombol, gbc);

        btnTambah.addActionListener(e -> tambahPenghuni());
        btnUbah.addActionListener(e -> ubahPenghuni());
        btnHapus.addActionListener(e -> hapusPenghuni());
        btnReset.addActionListener(e -> resetForm());

        add(panelForm, BorderLayout.NORTH);
    }

    private void tambahForm(
            JPanel panel,
            GridBagConstraints gbc,
            int baris,
            String label,
            JComponent input) {
        gbc.gridwidth = 1;
        gbc.gridx = 0;
        gbc.gridy = baris;
        panel.add(new JLabel(label), gbc);

        gbc.gridx = 1;
        panel.add(input, gbc);
    }

    private void buatTabel() {

        String[] kolom = {
                "ID", "Nama Lengkap", "NIK", "Nomor HP", "Alamat"
        };

        modelTabel = new DefaultTableModel(kolom, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabelPenghuni = new JTable(modelTabel);
        tabelPenghuni.setRowHeight(28);
        tabelPenghuni.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        tabelPenghuni.getSelectionModel()
                .addListSelectionListener(e -> {
                    if (!e.getValueIsAdjusting()
                            && tabelPenghuni.getSelectedRow() != -1) {
                        isiFormDariTabel();
                    }
                });

        JScrollPane scrollPane = new JScrollPane(tabelPenghuni);
        scrollPane.setBorder(
                BorderFactory.createTitledBorder("Daftar Data Penghuni"));

        add(scrollPane, BorderLayout.CENTER);
    }

    private void tampilkanDataPenghuni() {

        modelTabel.setRowCount(0);

        List<Penghuni> daftarPenghuni = penghuniDAO.getAllPenghuni();

        for (Penghuni penghuni : daftarPenghuni) {
            modelTabel.addRow(new Object[] {
                    penghuni.getIdPenghuni(),
                    penghuni.getNama(),
                    penghuni.getNik(),
                    penghuni.getNoHP(),
                    penghuni.getAlamat()
            });
        }
    }

    private boolean validasiForm() {

        if (txtNama.getText().trim().isEmpty()
                || txtNIK.getText().trim().isEmpty()
                || txtNoHP.getText().trim().isEmpty()
                || txtAlamat.getText().trim().isEmpty()) {

            JOptionPane.showMessageDialog(
                    this, "Semua data harus diisi.");
            return false;
        }

        if (!txtNIK.getText().trim().matches("\\d{16}")) {
            JOptionPane.showMessageDialog(
                    this, "NIK harus terdiri dari 16 angka.");
            return false;
        }

        if (!txtNoHP.getText().trim().matches("\\d{10,15}")) {
            JOptionPane.showMessageDialog(
                    this, "Nomor HP harus terdiri dari 10-15 angka.");
            return false;
        }

        return true;
    }

    private Penghuni buatObjekPenghuni(int id) {
        return new Penghuni(
                id,
                txtNama.getText().trim(),
                txtNIK.getText().trim(),
                txtNoHP.getText().trim(),
                txtAlamat.getText().trim());
    }

    private void tambahPenghuni() {

        if (!validasiForm()) {
            return;
        }

        Penghuni penghuni = buatObjekPenghuni(0);

        boolean berhasil = penghuniDAO.tambahPenghuni(penghuni);

        if (berhasil) {
            JOptionPane.showMessageDialog(
                    this, "Data penghuni berhasil ditambahkan!");
            tampilkanDataPenghuni();
            resetForm();
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Gagal menambahkan data. Pastikan NIK belum digunakan.");
        }
    }

    private void ubahPenghuni() {

        if (idPenghuniDipilih == -1) {
            JOptionPane.showMessageDialog(
                    this, "Pilih penghuni dari tabel terlebih dahulu.");
            return;
        }

        if (!validasiForm()) {
            return;
        }

        Penghuni penghuni = buatObjekPenghuni(idPenghuniDipilih);

        boolean berhasil = penghuniDAO.updatePenghuni(penghuni);

        if (berhasil) {
            JOptionPane.showMessageDialog(
                    this, "Data penghuni berhasil diubah!");
            tampilkanDataPenghuni();
            resetForm();
        } else {
            JOptionPane.showMessageDialog(
                    this, "Gagal mengubah data penghuni.");
        }
    }

    private void hapusPenghuni() {

        if (idPenghuniDipilih == -1) {
            JOptionPane.showMessageDialog(
                    this, "Pilih penghuni yang ingin dihapus.");
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
                this,
                "Yakin ingin menghapus data penghuni ini?",
                "Konfirmasi Hapus",
                JOptionPane.YES_NO_OPTION);

        if (konfirmasi == JOptionPane.YES_OPTION) {

            boolean berhasil = penghuniDAO.hapusPenghuni(idPenghuniDipilih);

            if (berhasil) {
                JOptionPane.showMessageDialog(
                        this, "Data penghuni berhasil dihapus!");
                tampilkanDataPenghuni();
                resetForm();
            } else {
                JOptionPane.showMessageDialog(
                        this,
                        "Gagal menghapus penghuni. Penghuni mungkin "
                                + "sudah memiliki riwayat reservasi.");
            }
        }
    }

    private void isiFormDariTabel() {

        int baris = tabelPenghuni.getSelectedRow();

        idPenghuniDipilih = Integer.parseInt(
                modelTabel.getValueAt(baris, 0).toString());

        txtNama.setText(
                modelTabel.getValueAt(baris, 1).toString());

        txtNIK.setText(
                modelTabel.getValueAt(baris, 2).toString());

        txtNoHP.setText(
                modelTabel.getValueAt(baris, 3).toString());

        txtAlamat.setText(
                modelTabel.getValueAt(baris, 4).toString());
    }

    private void resetForm() {

        idPenghuniDipilih = -1;

        txtNama.setText("");
        txtNIK.setText("");
        txtNoHP.setText("");
        txtAlamat.setText("");

        tabelPenghuni.clearSelection();
    }
}