-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Aug 24, 2024 at 09:40 AM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `bookmyshow`
--

DELIMITER $$
--
-- Procedures
--
CREATE DEFINER=`root`@`localhost` PROCEDURE `getBookings` (IN `Booking_id` INT, IN `Theatre_id` INT)   Insert into have values (Booking_id , Theatre_id )$$

DELIMITER ;

-- --------------------------------------------------------

--
-- Table structure for table `admin`
--

CREATE TABLE `admin` (
  `Admin_Id` int(11) NOT NULL,
  `Name` varchar(30) NOT NULL,
  `Password` varchar(30) NOT NULL,
  `Email` varchar(30) NOT NULL,
  `Phone_NO` longtext NOT NULL,
  `Theatre_Id` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `admin`
--

INSERT INTO `admin` (`Admin_Id`, `Name`, `Password`, `Email`, `Phone_NO`, `Theatre_Id`) VALUES
(1, 'chirag', '1234', 'chirag@1234', '1234567890', 105),
(2, 'ansh', '1234', 'ansh@1234', '1234567890', 101),
(10, 'op', '1234', 'op@1234', '1234567890', 103);

-- --------------------------------------------------------

--
-- Table structure for table `bookings`
--

CREATE TABLE `bookings` (
  `Booking_Id` int(11) NOT NULL,
  `User_Id` int(11) NOT NULL,
  `Movie_id` int(11) NOT NULL,
  `Theatre_Id` int(11) NOT NULL,
  `Seat` int(11) NOT NULL,
  `Date` date NOT NULL,
  `Time` time NOT NULL,
  `Total_Price` double NOT NULL,
  `Seat_type` varchar(30) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `bookings`
--

INSERT INTO `bookings` (`Booking_Id`, `User_Id`, `Movie_id`, `Theatre_Id`, `Seat`, `Date`, `Time`, `Total_Price`, `Seat_type`) VALUES
(101, 1, 3, 101, 5, '2024-08-25', '12:00:00', 2500, 'Diamond Seat'),
(102, 1, 4, 102, 5, '2024-08-26', '12:00:00', 4000, 'Gold Seat'),
(104, 1, 8, 104, 10, '2024-08-25', '16:30:00', 10000, 'Diamond Seat');

--
-- Triggers `bookings`
--
DELIMITER $$
CREATE TRIGGER `cancel` AFTER DELETE ON `bookings` FOR EACH ROW BEGIN
INSERT INTO cancel_booking VALUES(old.booking_id,old.user_id,old.movie_id,old.theatre_id,old.seat,old.date,old.time,old.total_price,old.seat_type);
END
$$
DELIMITER ;

-- --------------------------------------------------------

--
-- Table structure for table `cancel_booking`
--

CREATE TABLE `cancel_booking` (
  `Cancel_Id` int(11) NOT NULL,
  `User_Id` int(11) NOT NULL,
  `Movie_id` int(11) NOT NULL,
  `Theater_Id` int(11) NOT NULL,
  `Seat` int(11) NOT NULL,
  `Date` date NOT NULL,
  `Time` time NOT NULL,
  `Refund` double NOT NULL,
  `seat_type` varchar(30) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `cancel_booking`
--

INSERT INTO `cancel_booking` (`Cancel_Id`, `User_Id`, `Movie_id`, `Theater_Id`, `Seat`, `Date`, `Time`, `Refund`, `seat_type`) VALUES
(105, 1, 4, 104, 10, '2024-08-26', '12:00:00', 10000, 'Diamond Seat');

-- --------------------------------------------------------

--
-- Table structure for table `have`
--

CREATE TABLE `have` (
  `Booking_Id` int(11) NOT NULL,
  `Theatre_Id` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `have`
--

INSERT INTO `have` (`Booking_Id`, `Theatre_Id`) VALUES
(104, 104),
(97, 104);

-- --------------------------------------------------------

--
-- Table structure for table `theatre`
--

CREATE TABLE `theatre` (
  `Theatre_Id` int(11) NOT NULL,
  `Theatre_Name` varchar(30) NOT NULL,
  `Theatre_Location` varchar(30) NOT NULL,
  `Capacity` int(11) NOT NULL,
  `Price` double NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `theatre`
--

INSERT INTO `theatre` (`Theatre_Id`, `Theatre_Name`, `Theatre_Location`, `Capacity`, `Price`) VALUES
(101, 'PVR MOTERA', 'Ahmedabad', 90, 500),
(102, 'PVR ACROPOLIS', 'Ahmedabad', 85, 800),
(103, 'CITY GOLD MULTIPLEX', 'Ashram Road', 90, 600),
(104, 'RAJHANS', 'Vastral', 110, 1000),
(105, 'CINEPOLIS', 'Ahmedabad', 105, 750);

-- --------------------------------------------------------

--
-- Table structure for table `users`
--

CREATE TABLE `users` (
  `User_Id` int(11) NOT NULL,
  `Name` varchar(100) NOT NULL,
  `Password` varchar(100) NOT NULL,
  `Email` varchar(100) NOT NULL,
  `Phone_NO` longtext NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Dumping data for table `users`
--

INSERT INTO `users` (`User_Id`, `Name`, `Password`, `Email`, `Phone_NO`) VALUES
(1, 'Chirag', '1234', 'Chirag@1234', '1111111111'),
(2, 'Pratham', '5678', 'Pratham@5678', '2222222222'),
(3, 'Ansh', '1111', 'Ansh@1111', '3333333333'),
(4, 'Kavya', '0000', 'Kavya@0000', '4444444444'),
(6, 'kiran', '6666', 'kiran@6666', '1111111111');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `admin`
--
ALTER TABLE `admin`
  ADD PRIMARY KEY (`Admin_Id`);

--
-- Indexes for table `bookings`
--
ALTER TABLE `bookings`
  ADD PRIMARY KEY (`Booking_Id`);

--
-- Indexes for table `cancel_booking`
--
ALTER TABLE `cancel_booking`
  ADD PRIMARY KEY (`Cancel_Id`);

--
-- Indexes for table `theatre`
--
ALTER TABLE `theatre`
  ADD PRIMARY KEY (`Theatre_Id`);

--
-- Indexes for table `users`
--
ALTER TABLE `users`
  ADD PRIMARY KEY (`User_Id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
