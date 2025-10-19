-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Erstellungszeit: 04. Apr 2025 um 08:56
-- Server-Version: 10.4.32-MariaDB
-- PHP-Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Datenbank: `bibliotheksverwaltung`
--
CREATE DATABASE IF NOT EXISTS `bibliotheksverwaltung` DEFAULT CHARACTER SET latin1 COLLATE latin1_swedish_ci;
USE `bibliotheksverwaltung`;

-- --------------------------------------------------------

--
-- Tabellenstruktur für Tabelle `books`
--

CREATE TABLE `books` (
  `ID` int(11) NOT NULL,
  `AusleihGruppenID` int(11) NOT NULL,
  `BuchTitel` text NOT NULL,
  `Ausleihname` text NOT NULL,
  `status` enum('Borrowed','Return','Overdue','') NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=latin1 COLLATE=latin1_swedish_ci;

--
-- Daten für Tabelle `books`
--

INSERT INTO `books` (`ID`, `AusleihGruppenID`, `BuchTitel`, `Ausleihname`, `status`) VALUES
(1, 151, 'Buch Nummer1', 'Ausleihnamme Nummer1', 'Return'),
(2, 151, 'Buch Nummer2', 'Ausleihnamme Nummer2', 'Return'),
(5, 151, 'Buch Nummer5', 'Ausleihnamme Nummer5', 'Return'),
(8, 151, 'Buch Nummer8', 'Ausleihnamme Nummer8', 'Return'),
(14, 152, 'Buch Nummer4', 'Ausleihnamme Nummer4', 'Overdue'),
(15, 152, 'Buch Nummer5', 'Ausleihnamme Nummer5', 'Return'),
(16, 152, 'Buch Nummer6', 'Ausleihnamme Nummer6', 'Overdue'),
(17, 152, 'Buch Nummer7', 'Ausleihnamme Nummer7', 'Borrowed'),
(18, 152, 'Buch Nummer8', 'Ausleihnamme Nummer8', 'Overdue'),
(19, 152, 'Buch Nummer9', 'Ausleihnamme Nummer9', 'Borrowed'),
(20, 152, 'Buch Nummer10', 'Ausleihnamme Nummer10', 'Overdue'),
(21, 151, 'Buch Nummer1', 'Ausleihnamme Nummer1', 'Borrowed'),
(22, 151, 'Buch Nummer8', 'Ausleihnamme Nummer8', 'Borrowed'),
(23, 151, 'Buch Nummer1', 'Ausleihnamme Nummer1', 'Borrowed'),
(26, 151, 'Buch Nummer1', 'Ausleihnamme Nummer1', 'Borrowed'),
(27, 150, 'Princessin', 'khouloud', 'Borrowed'),
(29, 156, 'Princessin', 'khouloud', 'Return');

--
-- Indizes der exportierten Tabellen
--

--
-- Indizes für die Tabelle `books`
--
ALTER TABLE `books`
  ADD PRIMARY KEY (`ID`);

--
-- AUTO_INCREMENT für exportierte Tabellen
--

--
-- AUTO_INCREMENT für Tabelle `books`
--
ALTER TABLE `books`
  MODIFY `ID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=30;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
