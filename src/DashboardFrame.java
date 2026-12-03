package com.kosmate.ui;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

import com.kosmate.dao.KamarDAO;
import com.kosmate.dao.PenghuniDAO;
import com.kosmate.dao.ReservasiDAO;

public class DashboardFrame extends JFrame {

    private JPanel contentPanel;
    private JLabel judulHeader;

    private final Color DEEP_NAVY = new Color(9, 11, 60);
    private final Color NAVY = new Color(22, 32, 93);
    private final Color ROYAL_BLUE = new Color(36, 52, 146);
    private final Color BLUE = new Color(77, 92, 178);
    private final Color LIGHT_BLUE = new Color(123, 144, 214);
    private final Color PALE_BLUE = new Color(175, 191, 214);

    private final Color BACKGROUND = new Color(245, 247, 252);
    private final Color WHITE = Color.WHITE;
    private final Color TEXT_DARK = new Color(35, 42, 65);
    private final Color TEXT_GRAY = new Color(120, 130, 150);

    private final Color GREEN = new Color(25, 160, 120);
    private final Color YELLOW = new Color(225, 165, 45);
    private final Color RED = new Color(220, 75, 85);

    private JButton menuAktif;

    public DashboardFrame() {

        setTitle("KOSMATE - Kos Management System");
        setSize(1250, 780);
        setMinimumSize(new Dimension(1050, 680));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        buatSidebar();
        buatAreaUtama();

        setVisible(true);
    }

    // ================= SIDEBAR =================

    private void buatSidebar() {

        JPanel sidebar = new JPanel();
        sidebar.setBackground(DEEP_NAVY);
        sidebar.setPreferredSize(new Dimension(245, 780));
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(new EmptyBorder(35, 18, 25, 18));

        JLabel logo = new JLabel("KOSMATE");
        logo.setFont(new Font("Arial", Font.BOLD, 27));
        logo.setForeground(WHITE);
        logo.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel subtitle = new JLabel("KOS MANAGEMENT SYSTEM");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 10));
        subtitle.setForeground(PALE_BLUE);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);

        JPanel logoPanel = new JPanel();
        logoPanel.setOpaque(false);
        logoPanel.setLayout(new BoxLayout(logoPanel, BoxLayout.Y_AXIS));
        logoPanel.setBorder(new EmptyBorder(0, 12, 0, 0));
        logoPanel.add(logo);
        logoPanel.add(Box.createVerticalStrut(5));
        logoPanel.add(subtitle);

        sidebar.add(logoPanel);
        sidebar.add(Box.createVerticalStrut(55));

        tambahMenu(sidebar, "Dashboard", "home");
        tambahMenu(sidebar, "Data Kamar", "bed");
        tambahMenu(sidebar, "Data Penghuni", "users");
        tambahMenu(sidebar, "Reservasi", "calendar");
        tambahMenu(sidebar, "Tagihan", "receipt");
        tambahMenu(sidebar, "Pembayaran", "wallet");
        tambahMenu(sidebar, "Laporan", "chart");

        sidebar.add(Box.createVerticalGlue());

        JLabel footer = new JLabel("KOSMATE  •  ADMIN PANEL");
        footer.setFont(new Font("Arial", Font.PLAIN, 9));
        footer.setForeground(new Color(145, 155, 185));
        footer.setBorder(new EmptyBorder(0, 12, 5, 0));
        footer.setAlignmentX(Component.LEFT_ALIGNMENT);

        sidebar.add(footer);

        add(sidebar, BorderLayout.WEST);
    }

    private void tambahMenu(JPanel sidebar, String nama, String jenisIkon) {

        JButton tombol = new JButton(nama);
        tombol.setIcon(new SimpleIcon(jenisIkon, PALE_BLUE));
        tombol.setIconTextGap(16);

        tombol.setMaximumSize(new Dimension(Integer.MAX_VALUE, 48));
        tombol.setPreferredSize(new Dimension(205, 48));
        tombol.setAlignmentX(Component.LEFT_ALIGNMENT);

        tombol.setBackground(DEEP_NAVY);
        tombol.setForeground(new Color(220, 225, 240));
        tombol.setFont(new Font("Arial", Font.PLAIN, 14));

        tombol.setHorizontalAlignment(SwingConstants.LEFT);
        tombol.setBorder(new EmptyBorder(0, 14, 0, 10));
        tombol.setFocusPainted(false);
        tombol.setBorderPainted(false);
        tombol.setCursor(new Cursor(Cursor.HAND_CURSOR));

        tombol.addActionListener(e -> {

            if (menuAktif != null) {
                menuAktif.setBackground(DEEP_NAVY);
                menuAktif.setForeground(new Color(220, 225, 240));
                menuAktif.setIcon(new SimpleIcon(
                        jenisIkonUntukMenu(menuAktif.getText()),
                        PALE_BLUE));
            }

            menuAktif = tombol;
            tombol.setBackground(BLUE);
            tombol.setForeground(WHITE);
            tombol.setIcon(new SimpleIcon(jenisIkon, WHITE));

            if (nama.equals("Dashboard")) {
                judulHeader.setText("Dashboard Admin");
                tampilkanDashboard();
            } else {
                judulHeader.setText(nama);
                tampilkanHalaman(nama);
            }
        });

        sidebar.add(tombol);
        sidebar.add(Box.createVerticalStrut(9));

        if (nama.equals("Dashboard")) {
            menuAktif = tombol;
            tombol.setBackground(BLUE);
            tombol.setForeground(WHITE);
            tombol.setIcon(new SimpleIcon(jenisIkon, WHITE));
        }
    }

    private String jenisIkonUntukMenu(String nama) {

        switch (nama) {
            case "Dashboard":
                return "home";
            case "Data Kamar":
                return "bed";
            case "Data Penghuni":
                return "users";
            case "Reservasi":
                return "calendar";
            case "Tagihan":
                return "receipt";
            case "Pembayaran":
                return "wallet";
            case "Laporan":
                return "chart";
            default:
                return "home";
        }
    }

    // ================= AREA UTAMA =================

    private void buatAreaUtama() {

        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBackground(BACKGROUND);

        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(WHITE);
        header.setPreferredSize(new Dimension(1000, 75));
        header.setBorder(new EmptyBorder(15, 32, 15, 32));

        judulHeader = new JLabel("Dashboard Admin");
        judulHeader.setFont(new Font("Arial", Font.BOLD, 21));
        judulHeader.setForeground(TEXT_DARK);

        JLabel admin = new JLabel("Administrator");
        admin.setFont(new Font("Arial", Font.BOLD, 13));
        admin.setForeground(NAVY);

        header.add(judulHeader, BorderLayout.WEST);
        header.add(admin, BorderLayout.EAST);

        contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(BACKGROUND);
        contentPanel.setBorder(new EmptyBorder(32, 35, 30, 35));

        mainPanel.add(header, BorderLayout.NORTH);
        mainPanel.add(contentPanel, BorderLayout.CENTER);

        add(mainPanel, BorderLayout.CENTER);

        tampilkanDashboard();
    }

    // ================= DASHBOARD =================

    private void tampilkanDashboard() {

        contentPanel.removeAll();

        int totalKamar = new KamarDAO().getAllKamar().size();
        int totalPenghuni = new PenghuniDAO().getAllPenghuni().size();
        int totalReservasi = new ReservasiDAO().getAllReservasi().size();

        JPanel panel = new JPanel();

        panel.setOpaque(false);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        // =========================
        // BAGIAN SAMBUTAN
        // =========================

        JLabel judul = new JLabel("Selamat Datang di KOSMATE!");

        judul.setFont(new Font("Arial", Font.BOLD, 27));
        judul.setForeground(TEXT_DARK);
        judul.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel deskripsi = new JLabel(
                "Kelola seluruh aktivitas kos dengan lebih mudah dan terorganisasi.");

        deskripsi.setFont(new Font("Arial", Font.PLAIN, 14));
        deskripsi.setForeground(TEXT_GRAY);
        deskripsi.setAlignmentX(Component.LEFT_ALIGNMENT);

        panel.add(judul);
        panel.add(Box.createVerticalStrut(8));
        panel.add(deskripsi);
        panel.add(Box.createVerticalStrut(32));

        // =========================
        // KARTU STATISTIK DASHBOARD
        // =========================

        JPanel kartuPanel = new JPanel(
                new GridLayout(1, 3, 18, 18));

        kartuPanel.setOpaque(false);

        kartuPanel.setPreferredSize(
                new Dimension(860, 155));

        kartuPanel.setMaximumSize(
                new Dimension(860, 155));

        kartuPanel.setAlignmentX(
                Component.LEFT_ALIGNMENT);

        kartuPanel.add(buatKartu(
                "TOTAL KAMAR",
                String.valueOf(totalKamar),
                ROYAL_BLUE,
                "building"));

        kartuPanel.add(buatKartu(
                "TOTAL PENGHUNI",
                String.valueOf(totalPenghuni),
                GREEN,
                "users"));

        kartuPanel.add(buatKartu(
                "TOTAL RESERVASI",
                String.valueOf(totalReservasi),
                YELLOW,
                "calendar"));

        panel.add(kartuPanel);
        panel.add(Box.createVerticalStrut(28));

        // =========================
        // INFORMASI SISTEM
        // =========================

        JPanel infoPanel = new JPanel();

        infoPanel.setLayout(
                new BoxLayout(infoPanel, BoxLayout.Y_AXIS));

        infoPanel.setBackground(WHITE);

        infoPanel.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(232, 235, 244)),
                        new EmptyBorder(22, 25, 22, 25)));

        infoPanel.setAlignmentX(Component.LEFT_ALIGNMENT);

        infoPanel.setMaximumSize(
                new Dimension(Integer.MAX_VALUE, 140));

        JLabel infoTitle = new JLabel("Informasi Sistem");

        infoTitle.setFont(new Font("Arial", Font.BOLD, 17));
        infoTitle.setForeground(TEXT_DARK);

        JLabel infoText = new JLabel(
                "<html><div style='width:850px;'>"
                        + "KOSMATE merupakan aplikasi pengelolaan kos yang membantu admin "
                        + "mengelola data kos, "
                        + "dan laporan dalam satu sistem terintegrasi."
                        + "</div></html>");

        infoText.setFont(new Font("Arial", Font.PLAIN, 13));
        infoText.setForeground(TEXT_GRAY);

        infoPanel.add(infoTitle);
        infoPanel.add(Box.createVerticalStrut(13));
        infoPanel.add(infoText);

        panel.add(infoPanel);
        panel.add(Box.createVerticalStrut(28));

        // =========================
        // VISUALISASI KAMAR
        // =========================

        VisualisasiKamarPanel visualisasi = new VisualisasiKamarPanel();

        visualisasi.setAlignmentX(
                Component.LEFT_ALIGNMENT);

        visualisasi.setPreferredSize(
                new Dimension(860, 600));

        visualisasi.setMaximumSize(
                new Dimension(860, Integer.MAX_VALUE));

        panel.add(visualisasi);

        // =========================
        // SCROLL DASHBOARD
        // =========================

        JScrollPane scrollDashboard = new JScrollPane(panel);

        scrollDashboard.setBorder(null);
        scrollDashboard.setBackground(BACKGROUND);

        scrollDashboard.setVerticalScrollBarPolicy(
                JScrollPane.VERTICAL_SCROLLBAR_AS_NEEDED);

        scrollDashboard.setHorizontalScrollBarPolicy(
                JScrollPane.HORIZONTAL_SCROLLBAR_NEVER);

        scrollDashboard.getVerticalScrollBar().setUnitIncrement(18);

        panel.setMinimumSize(new Dimension(0, 0));

        scrollDashboard.getViewport().setBackground(BACKGROUND);

        contentPanel.add(scrollDashboard, BorderLayout.CENTER);

        contentPanel.revalidate();
        contentPanel.repaint();
    }

    // ================= KARTU STATISTIK =================

    private JPanel buatKartu(
            String judul, String nilai, Color warna, String jenisIkon) {

        JPanel kartu = new JPanel(new BorderLayout());

        kartu.setBackground(WHITE);

        kartu.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(232, 235, 244)),
                        new EmptyBorder(22, 22, 20, 22)));

        JPanel isi = new JPanel();

        isi.setOpaque(false);
        isi.setLayout(new BoxLayout(isi, BoxLayout.Y_AXIS));

        JLabel labelJudul = new JLabel(judul);
        labelJudul.setFont(new Font("Arial", Font.BOLD, 11));
        labelJudul.setForeground(TEXT_GRAY);

        JLabel labelNilai = new JLabel(nilai);
        labelNilai.setFont(new Font("Arial", Font.BOLD, 32));
        labelNilai.setForeground(warna);

        isi.add(labelJudul);
        isi.add(Box.createVerticalStrut(13));
        isi.add(labelNilai);

        JPanel iconPanel = new JPanel(new GridBagLayout());

        iconPanel.setPreferredSize(new Dimension(48, 48));

        iconPanel.setBackground(new Color(
                warna.getRed(),
                warna.getGreen(),
                warna.getBlue(),
                25));

        iconPanel.add(new JLabel(new SimpleIcon(jenisIkon, warna)));

        kartu.add(isi, BorderLayout.CENTER);
        kartu.add(iconPanel, BorderLayout.EAST);

        return kartu;
    }

    // ================= HALAMAN MENU =================

    private void tampilkanHalaman(String namaHalaman) {

        contentPanel.removeAll();

        if (namaHalaman.equals("Data Kamar")) {

            contentPanel.add(new DataKamarPanel(), BorderLayout.CENTER);

        } else if (namaHalaman.equals("Data Penghuni")) {

            contentPanel.add(new DataPenghuniPanel(), BorderLayout.CENTER);

        } else if (namaHalaman.equals("Reservasi")) {

            contentPanel.add(new DataReservasiPanel(), BorderLayout.CENTER);

        } else if (namaHalaman.equals("Tagihan")) {

            contentPanel.add(new DataTagihanPanel(), BorderLayout.CENTER);

        } else if (namaHalaman.equals("Pembayaran")) {

            contentPanel.add(new DataPembayaranPanel(), BorderLayout.CENTER);

        } else if (namaHalaman.equals("Laporan")) {

            contentPanel.add(new DataLaporanPanel(), BorderLayout.CENTER);
        }

        contentPanel.revalidate();
        contentPanel.repaint();
    }

    // ================= IKON CUSTOM JAVA =================

    private class SimpleIcon implements Icon {

        private String jenis;
        private Color warna;

        public SimpleIcon(String jenis, Color warna) {
            this.jenis = jenis;
            this.warna = warna;
        }

        @Override
        public int getIconWidth() {
            return 22;
        }

        @Override
        public int getIconHeight() {
            return 22;
        }

        @Override
        public void paintIcon(Component c, Graphics g, int x, int y) {

            Graphics2D g2 = (Graphics2D) g.create();

            g2.setColor(warna);

            g2.setStroke(new BasicStroke(
                    1.8f,
                    BasicStroke.CAP_ROUND,
                    BasicStroke.JOIN_ROUND));

            int a = x + 3;
            int b = y + 3;

            switch (jenis) {

                case "home":
                    g2.drawLine(a, b + 8, a + 8, b);
                    g2.drawLine(a + 8, b, a + 16, b + 8);
                    g2.drawRect(a + 3, b + 8, 10, 9);
                    g2.drawRect(a + 7, b + 12, 3, 5);
                    break;

                case "bed":
                    g2.drawLine(a, b + 4, a, b + 16);
                    g2.drawLine(a + 16, b + 8, a + 16, b + 16);
                    g2.drawLine(a, b + 11, a + 16, b + 11);
                    g2.drawLine(a + 3, b + 16, a + 3, b + 19);
                    g2.drawLine(a + 13, b + 16, a + 13, b + 19);
                    g2.drawRect(a + 2, b + 5, 5, 5);
                    break;

                case "users":
                    g2.drawOval(a + 5, b, 7, 7);
                    g2.drawArc(a + 2, b + 8, 14, 12, 0, 180);
                    g2.drawOval(a - 1, b + 3, 5, 5);
                    g2.drawOval(a + 13, b + 3, 5, 5);
                    break;

                case "calendar":
                    g2.drawRoundRect(a, b + 2, 17, 15, 2, 2);
                    g2.drawLine(a, b + 7, a + 17, b + 7);
                    g2.drawLine(a + 5, b, a + 5, b + 5);
                    g2.drawLine(a + 12, b, a + 12, b + 5);
                    g2.drawRect(a + 4, b + 10, 2, 2);
                    g2.drawRect(a + 10, b + 10, 2, 2);
                    break;

                case "receipt":
                    g2.drawLine(a + 3, b, a + 3, b + 18);
                    g2.drawLine(a + 3, b, a + 14, b);
                    g2.drawLine(a + 14, b, a + 14, b + 18);
                    g2.drawLine(a + 3, b + 18, a + 6, b + 16);
                    g2.drawLine(a + 6, b + 16, a + 9, b + 18);
                    g2.drawLine(a + 9, b + 18, a + 12, b + 16);
                    g2.drawLine(a + 12, b + 16, a + 14, b + 18);
                    g2.drawLine(a + 6, b + 5, a + 11, b + 5);
                    g2.drawLine(a + 6, b + 9, a + 11, b + 9);
                    break;

                case "wallet":
                    g2.drawRoundRect(a, b + 3, 17, 13, 3, 3);
                    g2.drawRoundRect(a + 9, b + 7, 9, 6, 2, 2);
                    g2.fillOval(a + 12, b + 9, 2, 2);
                    break;

                case "chart":
                    g2.drawLine(a + 2, b + 17, a + 2, b + 2);
                    g2.drawLine(a + 2, b + 17, a + 18, b + 17);
                    g2.drawLine(a + 5, b + 13, a + 9, b + 9);
                    g2.drawLine(a + 9, b + 9, a + 13, b + 11);
                    g2.drawLine(a + 13, b + 11, a + 18, b + 4);
                    break;

                case "building":
                    g2.drawRect(a + 2, b, 14, 18);
                    g2.drawRect(a + 5, b + 3, 3, 3);
                    g2.drawRect(a + 11, b + 3, 3, 3);
                    g2.drawRect(a + 5, b + 9, 3, 3);
                    g2.drawRect(a + 11, b + 9, 3, 3);
                    g2.drawRect(a + 7, b + 14, 4, 4);
                    break;
            }

            g2.dispose();
        }
    }
}