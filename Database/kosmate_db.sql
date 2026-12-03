-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Waktu pembuatan: 01 Des 2026 pada 08.41
-- Versi server: 10.4.32-MariaDB
-- Versi PHP: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `kosmate_db`
--

-- --------------------------------------------------------

--
-- Struktur dari tabel `admin`
--

CREATE TABLE `admin` (
  `id_admin` int(11) NOT NULL,
  `nama` varchar(100) NOT NULL,
  `username` varchar(50) NOT NULL,
  `password_hash` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `admin`
--

INSERT INTO `admin` (`id_admin`, `nama`, `username`, `password_hash`) VALUES
(1, 'Administrator', 'admin', '240be518fabd2724ddb6f04eeb1da5967448d7e831c08c8fa822809f74c720a9');

-- --------------------------------------------------------

--
-- Struktur dari tabel `kamar`
--

CREATE TABLE `kamar` (
  `id_kamar` int(11) NOT NULL,
  `nomor_kamar` varchar(10) NOT NULL,
  `jenis_kamar` enum('AC','NON_AC','ENSUITE') NOT NULL,
  `tarif_harian` decimal(12,2) NOT NULL,
  `tarif_bulanan` decimal(12,2) NOT NULL,
  `status_kamar` enum('KOSONG','TERISI') DEFAULT 'KOSONG'
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `kamar`
--

INSERT INTO `kamar` (`id_kamar`, `nomor_kamar`, `jenis_kamar`, `tarif_harian`, `tarif_bulanan`, `status_kamar`) VALUES
(1, 'A01', 'AC', 50000.00, 1000000.00, 'TERISI'),
(2, 'B01', 'NON_AC', 35000.00, 750000.00, 'KOSONG'),
(3, 'C01', 'ENSUITE', 65000.00, 1250000.00, 'KOSONG'),
(5, 'A02', 'AC', 50000.00, 1000000.00, 'TERISI'),
(6, 'B02', 'NON_AC', 35000.00, 750000.00, 'TERISI'),
(7, 'C02', 'ENSUITE', 65000.00, 1250000.00, 'TERISI'),
(8, 'A03', 'AC', 50000.00, 1000000.00, 'KOSONG'),
(9, 'B03', 'NON_AC', 35000.00, 750000.00, 'KOSONG'),
(10, 'C03', 'ENSUITE', 65000.00, 1250000.00, 'KOSONG'),
(11, 'A04', 'AC', 50000.00, 1000000.00, 'KOSONG'),
(12, 'A05', 'AC', 50000.00, 1000000.00, 'TERISI'),
(13, 'B04', 'NON_AC', 35000.00, 750000.00, 'KOSONG'),
(14, 'B05', 'NON_AC', 35000.00, 750000.00, 'KOSONG'),
(15, 'C04', 'ENSUITE', 65000.00, 1250000.00, 'KOSONG'),
(16, 'C05', 'ENSUITE', 65000.00, 1250000.00, 'KOSONG'),
(20, 'A06', 'AC', 50000.00, 1000000.00, 'KOSONG');

-- --------------------------------------------------------

--
-- Struktur dari tabel `pembayaran`
--

CREATE TABLE `pembayaran` (
  `id_pembayaran` int(11) NOT NULL,
  `id_tagihan` int(11) NOT NULL,
  `tanggal_bayar` date NOT NULL,
  `jumlah_bayar` decimal(12,2) NOT NULL,
  `metode_pembayaran` enum('TUNAI','TRANSFER','QRIS') NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `pembayaran`
--

INSERT INTO `pembayaran` (`id_pembayaran`, `id_tagihan`, `tanggal_bayar`, `jumlah_bayar`, `metode_pembayaran`) VALUES
(2, 1, '2026-11-11', 175000.00, 'QRIS'),
(3, 2, '2026-11-22', 140000.00, 'TUNAI'),
(4, 1, '2026-11-22', 100000.00, 'QRIS'),
(5, 5, '2026-11-24', 900000.00, 'TUNAI'),
(6, 4, '2026-11-24', 500000.00, 'TUNAI'),
(7, 4, '2026-11-24', 456666.00, 'TUNAI'),
(8, 3, '2026-11-25', 350000.00, 'TUNAI'),
(9, 3, '2026-11-25', 1050000.00, 'TUNAI'),
(10, 6, '2026-11-25', 1000000.00, 'TRANSFER');

-- --------------------------------------------------------

--
-- Struktur dari tabel `penghuni`
--

CREATE TABLE `penghuni` (
  `id_penghuni` int(11) NOT NULL,
  `nama` varchar(100) NOT NULL,
  `nik` varchar(20) NOT NULL,
  `no_hp` varchar(20) NOT NULL,
  `alamat` text DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `penghuni`
--

INSERT INTO `penghuni` (`id_penghuni`, `nama`, `nik`, `no_hp`, `alamat`) VALUES
(1, 'Salwa', '0000000000000001', '081234567890', 'Karawang'),
(4, 'Salsabila', '0000000000000003', '089765432187', 'Johar'),
(5, 'Anisa', '0000000000000004', '08123456789', 'Kepuh'),
(6, 'Alma', '0000000000000007', '082122139027', 'Cikampek'),
(7, 'Upin', '0000000000000008', '0082122190273', 'Malaysia'),
(8, 'Ipin', '0000000000000009', '091387298387', 'Kp. Durian Runtuh'),
(10, 'Savina', '0000000000000010', '081288778933', 'Jakarta'),
(11, 'Line', '0000000000000011', '085898220912', 'Cikarang Utara'),
(12, 'Fizi', '0000000000000012', '083134074916', 'Ahmad Yani No.29'),
(14, 'Ehsan', '0000000000000013', '0859143124964', 'Kp. Melati 07'),
(15, 'Caca', '0000000000000015', '083244586211', 'Johar Baru'),
(16, 'Mail', '0000000000000014', '085894841513', 'Malaysia'),
(17, 'Susanti', '0000000000000018', '085894841419', 'Malaysia');

-- --------------------------------------------------------

--
-- Struktur dari tabel `reservasi`
--

CREATE TABLE `reservasi` (
  `id_reservasi` int(11) NOT NULL,
  `id_penghuni` int(11) NOT NULL,
  `id_kamar` int(11) NOT NULL,
  `tanggal_mulai` date NOT NULL,
  `tanggal_selesai` date NOT NULL,
  `periode_sewa` enum('HARIAN','BULANAN') NOT NULL,
  `status_reservasi` enum('DIBOOKING','CHECK_IN','SELESAI','BATAL') DEFAULT 'DIBOOKING',
  `tanggal_check_in` date DEFAULT NULL,
  `tanggal_check_out` date DEFAULT NULL,
  `menggunakan_wifi` tinyint(1) NOT NULL DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `reservasi`
--

INSERT INTO `reservasi` (`id_reservasi`, `id_penghuni`, `id_kamar`, `tanggal_mulai`, `tanggal_selesai`, `periode_sewa`, `status_reservasi`, `tanggal_check_in`, `tanggal_check_out`, `menggunakan_wifi`) VALUES
(1, 4, 8, '2026-11-11', '2026-11-20', 'HARIAN', 'SELESAI', NULL, NULL, 1),
(2, 1, 3, '2026-11-15', '2026-12-15', 'BULANAN', 'BATAL', NULL, NULL, 1),
(3, 6, 1, '2026-11-19', '2026-12-19', 'BULANAN', 'CHECK_IN', NULL, NULL, 1),
(4, 5, 10, '2026-11-15', '2026-11-17', 'HARIAN', 'SELESAI', NULL, NULL, 1),
(5, 7, 5, '2026-11-22', '2026-11-30', 'HARIAN', 'CHECK_IN', NULL, NULL, 1),
(6, 8, 16, '2026-11-20', '2026-11-25', 'HARIAN', 'BATAL', NULL, NULL, 1),
(7, 10, 7, '2026-11-22', '2026-12-22', 'BULANAN', 'CHECK_IN', NULL, NULL, 1),
(8, 11, 6, '2026-11-23', '2026-11-30', 'HARIAN', 'CHECK_IN', NULL, NULL, 0),
(9, 1, 9, '2026-11-23', '2026-12-23', 'BULANAN', 'DIBOOKING', NULL, NULL, 0),
(11, 15, 12, '2026-11-23', '2026-12-23', 'BULANAN', 'CHECK_IN', NULL, NULL, 1),
(12, 16, 10, '2026-11-24', '2026-12-24', 'BULANAN', 'DIBOOKING', NULL, NULL, 0),
(13, 14, 13, '2026-11-24', '2026-12-24', 'BULANAN', 'DIBOOKING', NULL, NULL, 1),
(14, 12, 3, '2026-12-01', '2026-12-15', 'HARIAN', 'SELESAI', NULL, NULL, 0);

-- --------------------------------------------------------

--
-- Struktur dari tabel `tagihan`
--

CREATE TABLE `tagihan` (
  `id_tagihan` int(11) NOT NULL,
  `id_reservasi` int(11) NOT NULL,
  `id_tarif` int(11) NOT NULL,
  `tanggal_tagihan` date NOT NULL,
  `tanggal_jatuh_tempo` date NOT NULL,
  `periode_mulai` date NOT NULL,
  `periode_selesai` date NOT NULL,
  `jumlah_periode` int(11) NOT NULL,
  `periode_sewa` enum('HARIAN','BULANAN') NOT NULL,
  `biaya_sewa` decimal(12,2) NOT NULL,
  `biaya_utility` decimal(12,2) NOT NULL,
  `biaya_wifi` decimal(12,2) NOT NULL,
  `total_tagihan` decimal(12,2) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `tagihan`
--

INSERT INTO `tagihan` (`id_tagihan`, `id_reservasi`, `id_tarif`, `tanggal_tagihan`, `tanggal_jatuh_tempo`, `periode_mulai`, `periode_selesai`, `jumlah_periode`, `periode_sewa`, `biaya_sewa`, `biaya_utility`, `biaya_wifi`, `total_tagihan`) VALUES
(1, 1, 1, '2026-11-11', '2026-11-20', '2026-11-15', '2026-11-20', 5, 'HARIAN', 250000.00, 16666.67, 8333.33, 275000.00),
(2, 4, 1, '2026-11-19', '2026-11-30', '2026-11-15', '2026-11-17', 2, 'HARIAN', 130000.00, 6666.67, 3333.33, 140000.00),
(3, 7, 1, '2026-11-22', '2026-12-22', '2026-11-22', '2026-12-22', 1, 'BULANAN', 1250000.00, 100000.00, 50000.00, 1400000.00),
(4, 14, 1, '2026-11-24', '2026-12-15', '2026-12-01', '2026-12-15', 14, 'HARIAN', 910000.00, 46666.67, 0.00, 956666.67),
(5, 13, 1, '2026-11-24', '2026-12-30', '2026-11-24', '2026-12-24', 1, 'BULANAN', 750000.00, 100000.00, 50000.00, 900000.00),
(6, 11, 1, '2026-11-25', '2026-12-23', '2026-11-23', '2026-12-23', 1, 'BULANAN', 1000000.00, 100000.00, 50000.00, 1150000.00),
(7, 8, 1, '2026-11-25', '2026-11-30', '2026-11-23', '2026-11-30', 7, 'HARIAN', 245000.00, 23333.33, 0.00, 268333.33);

-- --------------------------------------------------------

--
-- Struktur dari tabel `tarif_tambahan`
--

CREATE TABLE `tarif_tambahan` (
  `id_tarif` int(11) NOT NULL,
  `tarif_utility_bulanan` decimal(12,2) NOT NULL,
  `tarif_wifi_bulanan` decimal(12,2) NOT NULL,
  `berlaku_mulai` date NOT NULL,
  `aktif` tinyint(1) DEFAULT 1
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data untuk tabel `tarif_tambahan`
--

INSERT INTO `tarif_tambahan` (`id_tarif`, `tarif_utility_bulanan`, `tarif_wifi_bulanan`, `berlaku_mulai`, `aktif`) VALUES
(1, 100000.00, 50000.00, '2026-11-09', 1);

--
-- Indexes for dumped tables
--

--
-- Indeks untuk tabel `admin`
--
ALTER TABLE `admin`
  ADD PRIMARY KEY (`id_admin`),
  ADD UNIQUE KEY `username` (`username`);

--
-- Indeks untuk tabel `kamar`
--
ALTER TABLE `kamar`
  ADD PRIMARY KEY (`id_kamar`),
  ADD UNIQUE KEY `nomor_kamar` (`nomor_kamar`);

--
-- Indeks untuk tabel `pembayaran`
--
ALTER TABLE `pembayaran`
  ADD PRIMARY KEY (`id_pembayaran`),
  ADD KEY `fk_pembayaran_tagihan` (`id_tagihan`);

--
-- Indeks untuk tabel `penghuni`
--
ALTER TABLE `penghuni`
  ADD PRIMARY KEY (`id_penghuni`),
  ADD UNIQUE KEY `nik` (`nik`);

--
-- Indeks untuk tabel `reservasi`
--
ALTER TABLE `reservasi`
  ADD PRIMARY KEY (`id_reservasi`),
  ADD KEY `fk_reservasi_penghuni` (`id_penghuni`),
  ADD KEY `fk_reservasi_kamar` (`id_kamar`);

--
-- Indeks untuk tabel `tagihan`
--
ALTER TABLE `tagihan`
  ADD PRIMARY KEY (`id_tagihan`),
  ADD UNIQUE KEY `uq_tagihan_periode` (`id_reservasi`,`periode_mulai`,`periode_selesai`),
  ADD KEY `fk_tagihan_tarif` (`id_tarif`);

--
-- Indeks untuk tabel `tarif_tambahan`
--
ALTER TABLE `tarif_tambahan`
  ADD PRIMARY KEY (`id_tarif`);

--
-- AUTO_INCREMENT untuk tabel yang dibuang
--

--
-- AUTO_INCREMENT untuk tabel `admin`
--
ALTER TABLE `admin`
  MODIFY `id_admin` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- AUTO_INCREMENT untuk tabel `kamar`
--
ALTER TABLE `kamar`
  MODIFY `id_kamar` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=21;

--
-- AUTO_INCREMENT untuk tabel `pembayaran`
--
ALTER TABLE `pembayaran`
  MODIFY `id_pembayaran` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=11;

--
-- AUTO_INCREMENT untuk tabel `penghuni`
--
ALTER TABLE `penghuni`
  MODIFY `id_penghuni` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=18;

--
-- AUTO_INCREMENT untuk tabel `reservasi`
--
ALTER TABLE `reservasi`
  MODIFY `id_reservasi` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=15;

--
-- AUTO_INCREMENT untuk tabel `tagihan`
--
ALTER TABLE `tagihan`
  MODIFY `id_tagihan` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=8;

--
-- AUTO_INCREMENT untuk tabel `tarif_tambahan`
--
ALTER TABLE `tarif_tambahan`
  MODIFY `id_tarif` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=2;

--
-- Ketidakleluasaan untuk tabel pelimpahan (Dumped Tables)
--

--
-- Ketidakleluasaan untuk tabel `pembayaran`
--
ALTER TABLE `pembayaran`
  ADD CONSTRAINT `fk_pembayaran_tagihan` FOREIGN KEY (`id_tagihan`) REFERENCES `tagihan` (`id_tagihan`);

--
-- Ketidakleluasaan untuk tabel `reservasi`
--
ALTER TABLE `reservasi`
  ADD CONSTRAINT `fk_reservasi_kamar` FOREIGN KEY (`id_kamar`) REFERENCES `kamar` (`id_kamar`),
  ADD CONSTRAINT `fk_reservasi_penghuni` FOREIGN KEY (`id_penghuni`) REFERENCES `penghuni` (`id_penghuni`);

--
-- Ketidakleluasaan untuk tabel `tagihan`
--
ALTER TABLE `tagihan`
  ADD CONSTRAINT `fk_tagihan_reservasi` FOREIGN KEY (`id_reservasi`) REFERENCES `reservasi` (`id_reservasi`),
  ADD CONSTRAINT `fk_tagihan_tarif` FOREIGN KEY (`id_tarif`) REFERENCES `tarif_tambahan` (`id_tarif`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
