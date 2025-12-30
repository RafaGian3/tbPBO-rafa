-- phpMyAdmin SQL Dump
-- version 5.2.2
-- https://www.phpmyadmin.net/
--
-- Host: localhost:3306
-- Generation Time: Dec 30, 2025 at 10:01 AM
-- Server version: 8.0.30
-- PHP Version: 8.1.10

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `badminton_db`
--

-- --------------------------------------------------------

--
-- Table structure for table `admin`
--

CREATE TABLE `admin` (
  `username` varchar(50) DEFAULT NULL,
  `password` varchar(50) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `admin`
--

INSERT INTO `admin` (`username`, `password`) VALUES
('admin', '123');

-- --------------------------------------------------------

--
-- Table structure for table `booking`
--

CREATE TABLE `booking` (
  `id` int NOT NULL,
  `nama` varchar(100) DEFAULT NULL,
  `telp` varchar(20) DEFAULT NULL,
  `tanggal` date DEFAULT NULL,
  `lapangan` int DEFAULT NULL,
  `jam_mulai` int DEFAULT NULL,
  `jam_selesai` int DEFAULT NULL,
  `pembayaran` double DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `booking`
--

INSERT INTO `booking` (`id`, `nama`, `telp`, `tanggal`, `lapangan`, `jam_mulai`, `jam_selesai`, `pembayaran`) VALUES
(5, 'gian', '08137107711', '2025-12-30', 1, 9, 20, 385000),
(6, 'rafa', '0813777111', '2025-12-31', 1, 7, 10, 105000),
(8, 'king', '08137107711', '2025-12-30', 1, 8, 9, 35000),
(9, 'kal', '081-1', '2025-12-03', 1, 7, 10, 105000),
(10, 'ka', '081112222', '2025-06-12', 1, 7, 10, 105000),
(11, 'Azka', '087107771120', '2026-01-02', 2, 8, 10, 70000),
(12, 's', '1221', '2025-12-28', 1, 7, 8, 35000),
(13, 'e', '0817171771', '2025-12-28', 1, 8, 9, 35000),
(14, 'kap', '0812939121', '2025-12-28', 1, 10, 12, 70000),
(15, 'ferdi', '08199922', '2025-12-30', 2, 23, 24, 35000),
(16, 'aldaw', '0812289101', '2025-12-31', 1, 10, 11, 35000),
(17, 'lutbox', '08122293293', '2025-12-31', 2, 7, 20, 455000),
(18, 'zikri', '081283289232', '2026-01-03', 2, 7, 9, 70000),
(19, 'Reyhan', '08112223201', '2026-01-01', 2, 7, 9, 70000),
(20, 'nadif', '081293131', '2026-01-01', 2, 17, 18, 35000),
(21, 'king', '01829138381', '2025-12-30', 1, 7, 8, 35000),
(22, 'Rafa', '081371077711', '2026-01-04', 1, 8, 12, 140000),
(23, 'Zikri', '085551202333', '2026-01-04', 1, 15, 19, 140000),
(24, 'Aldo', '0815712034441', '2026-01-04', 2, 7, 9, 70000),
(25, 'Nazel', '08171229222', '2026-01-01', 1, 7, 8, 35000);

--
-- Indexes for dumped tables
--

--
-- Indexes for table `booking`
--
ALTER TABLE `booking`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `booking`
--
ALTER TABLE `booking`
  MODIFY `id` int NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=26;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
