package com.kosmate.ui;

import com.kosmate.dao.ReservasiDAO;
import com.kosmate.dao.KamarDAO;
import com.kosmate.dao.PenghuniDAO;
import model.*;
import com.kosmate.service.ReservasiService;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.time.LocalDate;
import java.util.List;

public class DataReservasiPanel extends JPanel {

    private final ReservasiDAO reservasiDAO = new ReservasiDAO();
    private final KamarDAO kamarDAO = new KamarDAO();
    private final PenghuniDAO penghuniDAO = new PenghuniDAO();
    private final ReservasiService reservasiService = new ReservasiService();

    private JTable tabel;
    private DefaultTableModel model;

    private JComboBox<Penghuni> cbPenghuni;
    private JComboBox<Kamar> cbKamar;
    private JComboBox<String> cbPeriode;

    private JTextField txtMulai;
    private JTextField txtSelesai;

    private JCheckBox chkWifi;

    private int idTerpilih = -1;

    public DataReservasiPanel() {
        setLayout(new BorderLayout(15, 15));
        setBackground(new Color(245, 247, 250));
        setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        buatForm();
        buatTabel();
        muatData();
        muatPilihan();
    }

    private void buatForm() {

        JLabel judul = new JLabel("Data Reservasi");
        judul.setFont(new Font("Arial", Font.BOLD, 24));

        JPanel panelAtas = new JPanel(new BorderLayout());
        panelAtas.setOpaque(false);
        panelAtas.add(judul, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(3, 4, 10, 10));
        form.setBackground(Color.WHITE);
        form.setBorder(BorderFactory.createTitledBorder("Form Reservasi"));

        cbPenghuni = new JComboBox<>();
        cbKamar = new JComboBox<>();

        cbPeriode = new JComboBox<>(
                new String[] { "HARIAN", "BULANAN" });

        txtMulai = new JTextField();
        txtSelesai = new JTextField();

        chkWifi = new JCheckBox("Menggunakan Wi-Fi");
        chkWifi.setBackground(Color.WHITE);
        chkWifi.setSelected(false);

        form.add(new JLabel("Penghuni"));
        form.add(cbPenghuni);

        form.add(new JLabel("Kamar"));
        form.add(cbKamar);

        form.add(new JLabel("Tanggal Mulai (yyyy-mm-dd)"));
        form.add(txtMulai);

        form.add(new JLabel("Tanggal Selesai (yyyy-mm-dd)"));
        form.add(txtSelesai);

        form.add(new JLabel("Periode Sewa"));
        form.add(cbPeriode);

        form.add(new JLabel("Pilihan Wi-Fi"));
        form.add(chkWifi);

        JButton btnTambah = new JButton("Tambah");
        JButton btnUbah = new JButton("Ubah");
        JButton btnHapus = new JButton("Hapus");
        JButton btnReset = new JButton("Reset");

        btnTambah.addActionListener(e -> tambahReservasi());
        btnUbah.addActionListener(e -> ubahReservasi());
        btnHapus.addActionListener(e -> hapusReservasi());
        btnReset.addActionListener(e -> resetForm());

        JPanel tombol = new JPanel(new FlowLayout(FlowLayout.LEFT));
        tombol.setBackground(Color.WHITE);

        tombol.add(btnTambah);
        tombol.add(btnUbah);
        tombol.add(btnHapus);
        tombol.add(btnReset);

        JPanel panelForm = new JPanel(new BorderLayout(5, 5));
        panelForm.setBackground(Color.WHITE);
        panelForm.add(form, BorderLayout.CENTER);
        panelForm.add(tombol, BorderLayout.SOUTH);

        JPanel bagianAtas = new JPanel(new BorderLayout(10, 10));
        bagianAtas.setOpaque(false);
        bagianAtas.add(panelAtas, BorderLayout.NORTH);
        bagianAtas.add(panelForm, BorderLayout.CENTER);

        add(bagianAtas, BorderLayout.NORTH);
    }

    private void buatTabel() {

        model = new DefaultTableModel(
                new String[] {
                        "ID", "Nama Penghuni", "Nomor Kamar",
                        "Tanggal Mulai", "Tanggal Selesai",
                        "Periode", "Status"
                }, 0) {

            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tabel = new JTable(model);
        tabel.setRowHeight(28);
        tabel.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION);

        tabel.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()
                    && tabel.getSelectedRow() != -1) {
                isiForm();
            }
        });

        JPanel panelTabel = new JPanel(new BorderLayout(5, 10));
        panelTabel.setOpaque(false);

        JLabel label = new JLabel("Daftar Reservasi");
        label.setFont(new Font("Arial", Font.BOLD, 16));

        panelTabel.add(label, BorderLayout.NORTH);
        panelTabel.add(new JScrollPane(tabel), BorderLayout.CENTER);

        JPanel tombolStatus = new JPanel(
                new FlowLayout(FlowLayout.LEFT));

        JButton btnCheckIn = new JButton("Check-In");
        JButton btnCheckOut = new JButton("Check-Out");
        JButton btnBatal = new JButton("Batalkan");

        btnCheckIn.addActionListener(e -> prosesCheckIn());
        btnCheckOut.addActionListener(e -> prosesCheckOut());
        btnBatal.addActionListener(e -> batalkanReservasi());

        tombolStatus.add(btnCheckIn);
        tombolStatus.add(btnCheckOut);
        tombolStatus.add(btnBatal);

        panelTabel.add(tombolStatus, BorderLayout.SOUTH);

        add(panelTabel, BorderLayout.CENTER);
    }

    private void muatData() {

        model.setRowCount(0);

        List<Reservasi> daftar = reservasiDAO.getAllReservasi();

        for (Reservasi r : daftar) {

            model.addRow(new Object[] {
                    r.getIdReservasi(),
                    r.getPenghuni().getNama(),
                    r.getKamar().getNomorKamar(),
                    r.getTanggalMulai(),
                    r.getTanggalSelesai(),
                    r.getPeriodeSewa(),
                    r.getStatusReservasi()
            });
        }
    }

    private void muatPilihan() {

        cbPenghuni.removeAllItems();
        cbKamar.removeAllItems();

        for (Penghuni p : penghuniDAO.getAllPenghuni()) {
            cbPenghuni.addItem(p);
        }

        for (Kamar k : kamarDAO.getAllKamar()) {
            cbKamar.addItem(k);
        }

        cbPenghuni.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(
                    JList<?> list, Object value, int index,
                    boolean isSelected, boolean cellHasFocus) {

                super.getListCellRendererComponent(
                        list, value, index, isSelected, cellHasFocus);

                if (value instanceof Penghuni) {
                    setText(((Penghuni) value).getNama());
                }

                return this;
            }
        });

        cbKamar.setRenderer(new DefaultListCellRenderer() {
            @Override
            public Component getListCellRendererComponent(
                    JList<?> list, Object value, int index,
                    boolean isSelected, boolean cellHasFocus) {

                super.getListCellRendererComponent(
                        list, value, index, isSelected, cellHasFocus);

                if (value instanceof Kamar) {
                    Kamar kamar = (Kamar) value;
                    setText(kamar.getNomorKamar()
                            + " - " + kamar.getJenisKamar());
                }

                return this;
            }
        });
    }

    private void tambahReservasi() {

        try {

            Penghuni penghuni = (Penghuni) cbPenghuni.getSelectedItem();
            Kamar kamar = (Kamar) cbKamar.getSelectedItem();

            LocalDate mulai = LocalDate.parse(txtMulai.getText().trim());
            LocalDate selesai = LocalDate.parse(txtSelesai.getText().trim());

            String periode = cbPeriode.getSelectedItem().toString();

            boolean menggunakanWifi = chkWifi.isSelected();

            Reservasi reservasi = new Reservasi(
                    0, penghuni, kamar,
                    mulai, selesai, periode,
                    menggunakanWifi);

            if (reservasiService.tambahReservasi(reservasi)) {

                JOptionPane.showMessageDialog(
                        this, "Reservasi berhasil ditambahkan.");

                muatData();
                resetForm();

            } else {

                JOptionPane.showMessageDialog(
                        this, "Reservasi gagal ditambahkan. "
                                + "Periksa ketersediaan kamar.");
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this, "Periksa kembali data reservasi.\n"
                            + ex.getMessage());
        }
    }

    private void ubahReservasi() {

        if (idTerpilih == -1) {
            JOptionPane.showMessageDialog(
                    this, "Pilih reservasi terlebih dahulu.");
            return;
        }

        try {

            Penghuni penghuni = (Penghuni) cbPenghuni.getSelectedItem();
            Kamar kamar = (Kamar) cbKamar.getSelectedItem();

            LocalDate mulai = LocalDate.parse(txtMulai.getText().trim());
            LocalDate selesai = LocalDate.parse(txtSelesai.getText().trim());

            String periode = cbPeriode.getSelectedItem().toString();

            // Wi-Fi tetap mengikuti pilihan awal reservasi.
            Reservasi reservasiAwal = getReservasiTerpilih();

            if (reservasiAwal == null) {
                JOptionPane.showMessageDialog(
                        this, "Data reservasi tidak ditemukan.");
                return;
            }

            boolean menggunakanWifi = chkWifi.isSelected();

            Reservasi reservasi = new Reservasi(
                    idTerpilih, penghuni, kamar,
                    mulai, selesai, periode,
                    menggunakanWifi);

            if (reservasiService.updateReservasi(reservasi)) {

                JOptionPane.showMessageDialog(
                        this, "Reservasi berhasil diubah.");

                muatData();
                resetForm();

            } else {

                JOptionPane.showMessageDialog(
                        this, "Reservasi gagal diubah. "
                                + "Periksa jadwal kamar.");
            }

        } catch (Exception ex) {

            JOptionPane.showMessageDialog(
                    this, "Periksa kembali data.\n"
                            + ex.getMessage());
        }
    }

    private void hapusReservasi() {

        if (idTerpilih == -1) {
            JOptionPane.showMessageDialog(
                    this, "Pilih reservasi terlebih dahulu.");
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
                this,
                "Yakin ingin menghapus reservasi ini?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION);

        if (konfirmasi == JOptionPane.YES_OPTION) {

            if (reservasiDAO.hapusReservasi(idTerpilih)) {

                JOptionPane.showMessageDialog(
                        this, "Reservasi berhasil dihapus.");

                muatData();
                resetForm();

            } else {

                JOptionPane.showMessageDialog(
                        this, "Reservasi tidak dapat dihapus. "
                                + "Mungkin masih memiliki data tagihan.");
            }
        }
    }

    private void prosesCheckIn() {

        Reservasi reservasi = getReservasiTerpilih();

        if (reservasi == null) {
            return;
        }

        if (reservasiService.checkIn(reservasi)) {

            JOptionPane.showMessageDialog(
                    this, "Check-in berhasil.");

            muatData();
            resetForm();

        } else {

            JOptionPane.showMessageDialog(
                    this, "Check-in gagal.");
        }
    }

    private void prosesCheckOut() {

        Reservasi reservasi = getReservasiTerpilih();

        if (reservasi == null) {
            return;
        }

        if (reservasiService.checkOut(reservasi)) {

            JOptionPane.showMessageDialog(
                    this, "Check-out berhasil.");

            muatData();
            resetForm();

        } else {

            JOptionPane.showMessageDialog(
                    this, "Check-out gagal.");
        }
    }

    private void batalkanReservasi() {

        if (idTerpilih == -1) {
            JOptionPane.showMessageDialog(
                    this, "Pilih reservasi terlebih dahulu.");
            return;
        }

        int konfirmasi = JOptionPane.showConfirmDialog(
                this,
                "Yakin ingin membatalkan reservasi ini?",
                "Konfirmasi",
                JOptionPane.YES_NO_OPTION);

        if (konfirmasi == JOptionPane.YES_OPTION) {

            if (reservasiDAO.updateStatusReservasi(
                    idTerpilih, "BATAL")) {

                JOptionPane.showMessageDialog(
                        this, "Reservasi berhasil dibatalkan.");

                muatData();
                resetForm();

            } else {

                JOptionPane.showMessageDialog(
                        this, "Reservasi gagal dibatalkan.");
            }
        }
    }

    private Reservasi getReservasiTerpilih() {

        if (idTerpilih == -1) {
            JOptionPane.showMessageDialog(
                    this, "Pilih reservasi terlebih dahulu.");
            return null;
        }

        for (Reservasi r : reservasiDAO.getAllReservasi()) {
            if (r.getIdReservasi() == idTerpilih) {
                return r;
            }
        }

        return null;
    }

    private void isiForm() {

        int baris = tabel.getSelectedRow();

        idTerpilih = Integer.parseInt(
                model.getValueAt(baris, 0).toString());

        for (int i = 0; i < cbPenghuni.getItemCount(); i++) {
            Penghuni p = cbPenghuni.getItemAt(i);

            if (p.getIdPenghuni() == getIdPenghuniDariReservasi()) {
                cbPenghuni.setSelectedIndex(i);
                break;
            }
        }

        for (int i = 0; i < cbKamar.getItemCount(); i++) {
            Kamar k = cbKamar.getItemAt(i);

            if (k.getNomorKamar().equals(
                    model.getValueAt(baris, 2).toString())) {
                cbKamar.setSelectedIndex(i);
                break;
            }
        }

        txtMulai.setText(model.getValueAt(baris, 3).toString());
        txtSelesai.setText(model.getValueAt(baris, 4).toString());

        cbPeriode.setSelectedItem(
                model.getValueAt(baris, 5).toString());

        // Tampilkan pilihan Wi-Fi awal dan kunci saat edit.
        Reservasi reservasi = getReservasiTerpilih();

        if (reservasi != null) {
            chkWifi.setSelected(reservasi.isMenggunakanWifi());
        }

        chkWifi.setEnabled(true);
    }

    private int getIdPenghuniDariReservasi() {

        for (Reservasi r : reservasiDAO.getAllReservasi()) {
            if (r.getIdReservasi() == idTerpilih) {
                return r.getPenghuni().getIdPenghuni();
            }
        }

        return -1;
    }

    private void resetForm() {

        idTerpilih = -1;

        tabel.clearSelection();

        if (cbPenghuni.getItemCount() > 0) {
            cbPenghuni.setSelectedIndex(0);
        }

        if (cbKamar.getItemCount() > 0) {
            cbKamar.setSelectedIndex(0);
        }

        cbPeriode.setSelectedIndex(0);

        txtMulai.setText("");
        txtSelesai.setText("");

        // Pilihan Wi-Fi kembali tersedia untuk reservasi baru.
        chkWifi.setSelected(false);
        chkWifi.setEnabled(true);
    }
}