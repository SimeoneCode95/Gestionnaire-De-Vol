-- phpMyAdmin SQL Dump
-- version 5.1.2
-- https://www.phpmyadmin.net/
--
-- Host: localhost:3306
-- Generation Time: Jul 14, 2024 at 08:55 PM
-- Server version: 5.7.24
-- PHP Version: 8.3.1

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `bdvols`
--

-- --------------------------------------------------------

--
-- Table structure for table `flotte`
--

CREATE TABLE `flotte` (
  `ID` int(250) NOT NULL,
  `Numero de vol` int(250) NOT NULL,
  `Destination` varchar(250) NOT NULL,
  `Date de vol` date NOT NULL,
  `Nombre de place` int(250) NOT NULL,
  `Numero de l'avion` int(250) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8;

-- --------------------------------------------------------

--
-- Table structure for table `vols`
--

CREATE TABLE `vols` (
  `ID` int(11) NOT NULL,
  `Numero de vol` int(11) NOT NULL,
  `Destination` varchar(50) DEFAULT NULL,
  `Date de vol` date DEFAULT NULL,
  `Nombre de place` int(11) DEFAULT NULL,
  `Numero de l'avion` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

--
-- Indexes for dumped tables
--

--
-- Indexes for table `flotte`
--
ALTER TABLE `flotte`
  ADD PRIMARY KEY (`Numero de vol`),
  ADD KEY `fk_vols_flotte` (`Numero de l'avion`);

--
-- Indexes for table `vols`
--
ALTER TABLE `vols`
  ADD PRIMARY KEY (`Numero de l'avion`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `flotte`
--
ALTER TABLE `flotte`
  MODIFY `Numero de vol` int(250) NOT NULL AUTO_INCREMENT;

--
-- Constraints for dumped tables
--

--
-- Constraints for table `flotte`
--
ALTER TABLE `flotte`
  ADD CONSTRAINT `fk_vols_flotte` FOREIGN KEY (`Numero de l'avion`) REFERENCES `vols` (`Numero de l'avion`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
