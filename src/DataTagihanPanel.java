package com.kosmate.ui;

import com.kosmate.dao.TagihanDAO;
import com.kosmate.dao.ReservasiDAO;
import com.kosmate.dao.PembayaranDAO;
import com.kosmate.service.PerhitunganBiayaService;
import model.*;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.List;

public class DataTagihanPanel extends JPanel {

        private final TagihanDAO tagihanDAO = new TagihanDAO();
        private final ReservasiDAO reservasiDAO = new ReservasiDAO();
        private final PembayaranDAO pembayaranDAO = new PembayaranDAO();
        private final PerhitunganBiayaService biayaService = new PerhitunganBiayaService();

        private JComboBox<Reservasi> cbReservasi;
        private JTextField txtJatuhTempo;
        private JTable tabel;
        private DefaultTableModel model;

        public DataTagihanPanel() {

                setLayout(new BorderLayout(15, 15));
                setBackground(new Color(245, 247, 250));
                setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

                buatForm();
                buatTabel();
                muatReservasi();
                muatData();
        }

        // ================= FORM PEMBUATAN TAGIHAN =================
        private void buatForm() {

                JLabel judul = new JLabel("Data Tagihan");
                judul.setFont(new Font("Arial", Font.BOLD, 24));

                cbReservasi = new JComboBox<>();
                txtJatuhTempo = new JTextField();

                JPanel form = new JPanel(new GridLayout(2, 2, 10, 10));
                form.setBackground(Color.WHITE);
                form.setBorder(BorderFactory.createTitledBorder("Buat Tagihan"));

                form.add(new JLabel("Pilih Reservasi"));
                form.add(cbReservasi);

                form.add(new JLabel("Tanggal Jatuh Tempo (yyyy-mm-dd)"));
                form.add(txtJatuhTempo);

                JButton btnBuat = new JButton("Buat Tagihan");
                JButton btnReset = new JButton("Reset");

                btnBuat.addActionListener(e -> buatTagihan());
                btnReset.addActionListener(e -> resetForm());

                JPanel tombol = new JPanel(new FlowLayout(FlowLayout.LEFT));
                tombol.setBackground(Color.WHITE);
                tombol.add(btnBuat);
                tombol.add(btnReset);

                JPanel panelForm = new JPanel(new BorderLayout(5, 5));
                panelForm.setOpaque(false);
                panelForm.add(judul, BorderLayout.NORTH);
                panelForm.add(form, BorderLayout.CENTER);
                panelForm.add(tombol, BorderLayout.SOUTH);

                add(panelForm, BorderLayout.NORTH);

                cbReservasi.setRenderer(new DefaultListCellRenderer() {
                        @Override
                        public Component getListCellRendererComponent(
                                        JList<?> list, Object value, int index,
                                        boolean isSelected, boolean cellHasFocus) {

                                super.getListCellRendererComponent(
                                                list, value, index, isSelected, cellHasFocus);

                                if (value instanceof Reservasi) {
                                        Reservasi r = (Reservasi) value;

                                        setText("Reservasi #" + r.getIdReservasi()
                                                        + " - " + r.getPenghuni().getNama()
                                                        + " - Kamar " + r.getKamar().getNomorKamar());
                                }

                                return this;
                        }
                });
        }

        // ================= TABEL TAGIHAN =================
        private void buatTabel() {

                model = new DefaultTableModel(
                                new String[] {
                                                "ID Tagihan",
                                                "Nama Penghuni",
                                                "Nomor Kamar",
                                                "Tanggal Tagihan",
                                                "Jatuh Tempo",
                                                "Biaya Sewa",
                                                "Biaya Utility",
                                                "Biaya Wi-Fi",
                                                "Total Tagihan",
                                                "Keterangan"
                                }, 0) {

                        @Override
                        public boolean isCellEditable(int row, int column) {
                                return false;
                        }
                };

                tabel = new JTable(model);
                tabel.setRowHeight(25);

                JScrollPane scrollPane = new JScrollPane(tabel);

                JButton btnHapus = new JButton("Hapus Tagihan");
                btnHapus.addActionListener(e -> hapusTagihan());

                JPanel panelBawah = new JPanel(new BorderLayout());
                panelBawah.setBackground(Color.WHITE);
                panelBawah.add(btnHapus, BorderLayout.EAST);

                JPanel panelTabel = new JPanel(new BorderLayout(5, 5));
                panelTabel.setBackground(Color.WHITE);
                panelTabel.setBorder(BorderFactory.createTitledBorder(
                                "Daftar Tagihan"));

                panelTabel.add(scrollPane, BorderLayout.CENTER);
                panelTabel.add(panelBawah, BorderLayout.SOUTH);

                add(panelTabel, BorderLayout.CENTER);
        }

        // ================= MENGAMBIL DATA RESERVASI =================
        private void muatReservasi() {

                cbReservasi.removeAllItems();

                List<Reservasi> daftar = reservasiDAO.getAllReservasi();

                for (Reservasi r : daftar) {

                        if (!"BATAL".equals(r.getStatusReservasi())
                                        && !"SELESAI".equals(r.getStatusReservasi())) {

                                cbReservasi.addItem(r);
                        }
                }
        }

        // ================= MENAMPILKAN DATA TAGIHAN =================
        private void muatData() {

                model.setRowCount(0);

                List<Tagihan> daftar = tagihanDAO.getAllTagihan();
                List<Pembayaran> daftarPembayaran = pembayaranDAO.getAllPembayaran();

                for (Tagihan t : daftar) {

                        Reservasi r = t.getReservasi();

                        double sudahDibayar = 0;

                        for (Pembayaran p : daftarPembayaran) {
                                if (p.getTagihan().getIdTagihan() == t.getIdTagihan()) {
                                        sudahDibayar += p.getJumlahBayar();
                                }
                        }

                        String keterangan;

                        if (sudahDibayar >= t.hitungTotalTagihan() - 0.01) {
                                keterangan = "SELESAI";
                        } else {
                                keterangan = "BELUM DIBAYARKAN";
                        }

                        model.addRow(new Object[] {
                                        t.getIdTagihan(),
                                        r.getPenghuni().getNama(),
                                        r.getKamar().getNomorKamar(),
                                        t.getTanggalTagihan(),
                                        t.getTanggalJatuhTempo(),
                                        formatRupiah(t.getBiayaSewa()),
                                        formatRupiah(t.getBiayaUtility()),
                                        formatRupiah(t.getBiayaWifi()),
                                        formatRupiah(t.hitungTotalTagihan()),
                                        keterangan
                        });
                }
        }

        // ================= MEMBUAT TAGIHAN =================
        private void buatTagihan() {

                try {

                        Reservasi reservasiDipilih = (Reservasi) cbReservasi.getSelectedItem();

                        if (reservasiDipilih == null) {
                                JOptionPane.showMessageDialog(
                                                this, "Belum ada reservasi yang tersedia.");
                                return;
                        }

                        // Ambil ulang data reservasi terbaru langsung dari database.
                        Reservasi reservasi = null;

                        for (Reservasi r : reservasiDAO.getAllReservasi()) {
                                if (r.getIdReservasi() == reservasiDipilih.getIdReservasi()) {
                                        reservasi = r;
                                        break;
                                }
                        }

                        if (reservasi == null) {
                                JOptionPane.showMessageDialog(
                                                this, "Data reservasi tidak ditemukan. Silakan muat ulang.");
                                return;
                        }

                        LocalDate jatuhTempo = LocalDate.parse(
                                        txtJatuhTempo.getText().trim());

                        LocalDate tanggalTagihan = LocalDate.now();

                        if (!jatuhTempo.isAfter(tanggalTagihan)) {
                                JOptionPane.showMessageDialog(
                                                this, "Tanggal jatuh tempo harus setelah "
                                                                + "tanggal tagihan.");
                                return;
                        }

                        LocalDate mulai = reservasi.getTanggalMulai();
                        LocalDate selesai = reservasi.getTanggalSelesai();

                        boolean bulanan = "BULANAN".equals(
                                        reservasi.getPeriodeSewa());

                        int jumlahPeriode;

                        if (bulanan) {
                                jumlahPeriode = (int) ChronoUnit.MONTHS.between(
                                                mulai, selesai);
                        } else {
                                jumlahPeriode = (int) ChronoUnit.DAYS.between(
                                                mulai, selesai);
                        }

                        if (jumlahPeriode <= 0) {
                                JOptionPane.showMessageDialog(
                                                this, "Durasi reservasi tidak valid untuk "
                                                                + "menghitung tagihan.");
                                return;
                        }

                        double biayaSewa = biayaService.hitungBiayaSewa(
                                        reservasi.getKamar(), jumlahPeriode, bulanan);

                        double biayaUtility = biayaService.hitungBiayaUtility(
                                        jumlahPeriode, bulanan);

                        double biayaWifi = biayaService.hitungBiayaWifi(
                                        jumlahPeriode, bulanan, reservasi.isMenggunakanWifi());

                        Tagihan tagihan = new Tagihan(
                                        0,
                                        reservasi,
                                        tanggalTagihan,
                                        jatuhTempo,
                                        biayaSewa,
                                        biayaUtility,
                                        biayaWifi);

                        int idTarif = tagihanDAO.getIdTarifAktif();

                        if (idTarif == -1) {
                                JOptionPane.showMessageDialog(
                                                this, "Tarif aktif tidak ditemukan. "
                                                                + "Periksa tabel tarif_tambahan.");
                                return;
                        }

                        int konfirmasi = JOptionPane.showConfirmDialog(
                                        this,
                                        "Rincian Tagihan:\n\n"
                                                        + "Biaya Sewa: " + formatRupiah(biayaSewa) + "\n"
                                                        + "Biaya Utility: " + formatRupiah(biayaUtility) + "\n"
                                                        + "Biaya Wi-Fi: " + formatRupiah(biayaWifi) + "\n"
                                                        + "------------------------------\n"
                                                        + "Total: " + formatRupiah(
                                                                        tagihan.hitungTotalTagihan()),
                                        "Konfirmasi Tagihan",
                                        JOptionPane.YES_NO_OPTION);

                        if (konfirmasi != JOptionPane.YES_OPTION) {
                                return;
                        }

                        boolean berhasil = tagihanDAO.tambahTagihan(
                                        tagihan,
                                        idTarif,
                                        mulai,
                                        selesai,
                                        jumlahPeriode);

                        if (berhasil) {

                                JOptionPane.showMessageDialog(
                                                this, "Tagihan berhasil dibuat.");

                                muatData();
                                resetForm();

                        } else {

                                JOptionPane.showMessageDialog(
                                                this, "Tagihan gagal dibuat. "
                                                                + "Periksa kemungkinan tagihan untuk "
                                                                + "periode tersebut sudah ada.");
                        }

                } catch (Exception ex) {

                        JOptionPane.showMessageDialog(
                                        this, "Gagal membuat tagihan:\n"
                                                        + ex.getMessage());
                }
        }

        // ================= MENGHAPUS TAGIHAN =================
        private void hapusTagihan() {

                int baris = tabel.getSelectedRow();

                if (baris == -1) {
                        JOptionPane.showMessageDialog(
                                        this, "Pilih tagihan yang ingin dihapus.");
                        return;
                }

                baris = tabel.convertRowIndexToModel(baris);

                int idTagihan = Integer.parseInt(
                                model.getValueAt(baris, 0).toString());

                int konfirmasi = JOptionPane.showConfirmDialog(
                                this,
                                "Yakin ingin menghapus tagihan ini?",
                                "Konfirmasi",
                                JOptionPane.YES_NO_OPTION);

                if (konfirmasi == JOptionPane.YES_OPTION) {

                        if (tagihanDAO.hapusTagihan(idTagihan)) {

                                JOptionPane.showMessageDialog(
                                                this, "Tagihan berhasil dihapus.");

                                muatData();

                        } else {

                                JOptionPane.showMessageDialog(
                                                this, "Tagihan tidak dapat dihapus. "
                                                                + "Mungkin sudah memiliki data pembayaran.");
                        }
                }
        }

        // ================= RESET FORM =================
        private void resetForm() {

                if (cbReservasi.getItemCount() > 0) {
                        cbReservasi.setSelectedIndex(0);
                }

                txtJatuhTempo.setText("");
        }

        // ================= FORMAT RUPIAH =================
        private String formatRupiah(double angka) {
                return String.format(
                                java.util.Locale.forLanguageTag("id-ID"),
                                "Rp %,.0f", angka);
        }
}