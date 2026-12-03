package com.kosmate.ui;

import com.kosmate.service.AuthService;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.awt.geom.Path2D;

public class LoginFrame extends JFrame {

    private JTextField usernameField;
    private JPasswordField passwordField;

    private final AuthService authService = new AuthService();

    private final Color NAVY = new Color(9, 11, 60);
    private final Color BLUE = new Color(37, 60, 151);
    private final Color BACKGROUND = new Color(245, 247, 252);
    private final Color WHITE = Color.WHITE;
    private final Color TEXT = new Color(35, 45, 70);
    private final Color MUTED = new Color(125, 135, 155);

    public LoginFrame() {

        setTitle("KOSMATE - Login Admin");
        setSize(1360, 800);
        setMinimumSize(new Dimension(1100, 700));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(1, 2));

        // PANEL KIRI
        JPanel leftPanel = new JPanel();
        leftPanel.setBackground(NAVY);
        leftPanel.setLayout(new BoxLayout(leftPanel, BoxLayout.Y_AXIS));
        leftPanel.setBorder(new EmptyBorder(0, 40, 0, 40));

        JLabel logo = new JLabel("KOSMATE");
        logo.setFont(new Font("Arial", Font.BOLD, 52));
        logo.setForeground(WHITE);
        logo.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("KOS MANAGEMENT SYSTEM");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(new Color(175, 185, 220));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        HouseIcon houseIcon = new HouseIcon();
        houseIcon.setAlignmentX(Component.CENTER_ALIGNMENT);

        // TAGLINE BAGIAN KIRI
        JLabel tagline = new JLabel(
                "<html><center>"
                        + "Pengelolaan Kos<br>"
                        + "Lebih Mudah dan Terorganisasi"
                        + "</center></html>");

        tagline.setFont(new Font("Arial", Font.BOLD, 23));
        tagline.setForeground(WHITE);
        tagline.setHorizontalAlignment(SwingConstants.CENTER);
        tagline.setAlignmentX(Component.CENTER_ALIGNMENT);

        // DESKRIPSI BAGIAN KIRI
        JLabel description = new JLabel(
                "<html><center>"
                        + "Satu sistem untuk mengelola<br>"
                        + "kamar, penghuni, dan transaksi kos."
                        + "</center></html>");

        description.setFont(new Font("Arial", Font.PLAIN, 15));
        description.setForeground(new Color(205, 210, 230));
        description.setHorizontalAlignment(SwingConstants.CENTER);
        description.setAlignmentX(Component.CENTER_ALIGNMENT);

        leftPanel.add(Box.createVerticalGlue());
        leftPanel.add(logo);
        leftPanel.add(Box.createVerticalStrut(12));
        leftPanel.add(subtitle);
        leftPanel.add(Box.createVerticalStrut(65));
        leftPanel.add(houseIcon);
        leftPanel.add(Box.createVerticalStrut(55));
        leftPanel.add(tagline);
        leftPanel.add(Box.createVerticalStrut(22));
        leftPanel.add(description);
        leftPanel.add(Box.createVerticalGlue());

        // PANEL KANAN
        JPanel rightPanel = new JPanel(new GridBagLayout());
        rightPanel.setBackground(BACKGROUND);

        JPanel card = new JPanel();
        card.setBackground(WHITE);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(new EmptyBorder(55, 65, 45, 65));
        card.setPreferredSize(new Dimension(550, 610));

        JLabel welcome = new JLabel("Selamat Datang!");
        welcome.setFont(new Font("Arial", Font.BOLD, 32));
        welcome.setForeground(TEXT);
        welcome.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel welcomeDescription = new JLabel(
                "Silakan login untuk melanjutkan.");
        welcomeDescription.setFont(new Font("Arial", Font.PLAIN, 16));
        welcomeDescription.setForeground(MUTED);
        welcomeDescription.setAlignmentX(Component.CENTER_ALIGNMENT);

        // FORM DENGAN LEBAR TETAP AGAR POSISINYA CENTER
        JPanel formPanel = new JPanel();
        formPanel.setBackground(WHITE);
        formPanel.setLayout(new BoxLayout(formPanel, BoxLayout.Y_AXIS));
        formPanel.setPreferredSize(new Dimension(360, 230));
        formPanel.setMaximumSize(new Dimension(360, 230));
        formPanel.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel usernameLabel = new JLabel("Username");
        usernameLabel.setFont(new Font("Arial", Font.BOLD, 15));
        usernameLabel.setForeground(TEXT);
        usernameLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        usernameField = new JTextField();
        usernameField.setFont(new Font("Arial", Font.PLAIN, 15));
        usernameField.setMaximumSize(new Dimension(360, 50));
        usernameField.setPreferredSize(new Dimension(360, 50));
        usernameField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 225, 235)),
                new EmptyBorder(8, 12, 8, 12)));
        usernameField.setAlignmentX(Component.LEFT_ALIGNMENT);

        JLabel passwordLabel = new JLabel("Password");
        passwordLabel.setFont(new Font("Arial", Font.BOLD, 15));
        passwordLabel.setForeground(TEXT);
        passwordLabel.setAlignmentX(Component.LEFT_ALIGNMENT);

        passwordField = new JPasswordField();
        passwordField.setFont(new Font("Arial", Font.PLAIN, 15));
        passwordField.setMaximumSize(new Dimension(360, 50));
        passwordField.setPreferredSize(new Dimension(360, 50));
        passwordField.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(new Color(220, 225, 235)),
                new EmptyBorder(8, 12, 8, 12)));
        passwordField.setAlignmentX(Component.LEFT_ALIGNMENT);

        formPanel.add(usernameLabel);
        formPanel.add(Box.createVerticalStrut(12));
        formPanel.add(usernameField);
        formPanel.add(Box.createVerticalStrut(25));
        formPanel.add(passwordLabel);
        formPanel.add(Box.createVerticalStrut(12));
        formPanel.add(passwordField);

        JButton loginButton = new JButton("LOGIN");
        loginButton.setFont(new Font("Arial", Font.BOLD, 16));
        loginButton.setForeground(WHITE);
        loginButton.setBackground(BLUE);
        loginButton.setFocusPainted(false);
        loginButton.setBorderPainted(false);
        loginButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        loginButton.setMaximumSize(new Dimension(440, 58));
        loginButton.setPreferredSize(new Dimension(440, 58));
        loginButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        loginButton.addActionListener(e -> prosesLogin());
        passwordField.addActionListener(e -> prosesLogin());

        JLabel footer = new JLabel("KOSMATE  |  ADMIN ACCESS");
        footer.setFont(new Font("Arial", Font.PLAIN, 12));
        footer.setForeground(MUTED);
        footer.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(Box.createVerticalGlue());
        card.add(welcome);
        card.add(Box.createVerticalStrut(15));
        card.add(welcomeDescription);
        card.add(Box.createVerticalStrut(55));
        card.add(formPanel);
        card.add(Box.createVerticalStrut(45));
        card.add(loginButton);
        card.add(Box.createVerticalStrut(30));
        card.add(footer);
        card.add(Box.createVerticalGlue());

        rightPanel.add(card);

        add(leftPanel);
        add(rightPanel);

        setVisible(true);
    }

    // IKON RUMAH
    private class HouseIcon extends JPanel {

        public HouseIcon() {
            setOpaque(false);
            setPreferredSize(new Dimension(110, 110));
            setMaximumSize(new Dimension(110, 110));
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON);

            g2.setColor(BLUE);
            g2.fillOval(0, 0, 110, 110);

            g2.setColor(new Color(155, 175, 245));
            g2.setStroke(new BasicStroke(
                    4, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));

            // Atap rumah
            Path2D roof = new Path2D.Double();
            roof.moveTo(25, 52);
            roof.lineTo(55, 25);
            roof.lineTo(85, 52);
            g2.draw(roof);

            // Badan rumah
            g2.drawRect(34, 50, 42, 39);

            // Pintu
            g2.drawRect(49, 67, 13, 22);

            g2.dispose();
        }
    }

    // PROSES LOGIN
    private void prosesLogin() {

        String username = usernameField.getText().trim();
        String password = new String(passwordField.getPassword());

        if (username.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Username dan password harus diisi!",
                    "Peringatan",
                    JOptionPane.WARNING_MESSAGE);
            return;
        }

        boolean berhasil = authService.login(username, password);

        if (berhasil) {

            JOptionPane.showMessageDialog(
                    this,
                    "Login berhasil! Selamat datang di KOSMATE.");

            dispose();
            new DashboardFrame();

        } else {

            JOptionPane.showMessageDialog(
                    this,
                    "Username atau password salah!",
                    "Login Gagal",
                    JOptionPane.ERROR_MESSAGE);
        }
    }
}