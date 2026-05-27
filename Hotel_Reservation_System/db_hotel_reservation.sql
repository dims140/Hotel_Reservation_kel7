CREATE DATABASE IF NOT EXISTS `db_hotel_reservation`;
USE `db_hotel_reservation`;

-- Table structure for `rooms`
CREATE TABLE IF NOT EXISTS `rooms` (
  `room_id` INT(11) NOT NULL AUTO_INCREMENT,
  `room_number` VARCHAR(10) NOT NULL UNIQUE,
  `room_type` ENUM('VIP', 'Regular') NOT NULL,
  `price_per_night` DECIMAL(10, 2) NOT NULL,
  `status` ENUM('Available', 'Occupied', 'Maintenance') NOT NULL DEFAULT 'Available',
  PRIMARY KEY (`room_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Inserting sample data for `rooms`
INSERT INTO `rooms` (`room_number`, `room_type`, `price_per_night`, `status`) VALUES
('101', 'Regular', 500000.00, 'Available'),
('102', 'Regular', 500000.00, 'Available'),
('103', 'VIP', 1000000.00, 'Available'),
('201', 'Regular', 500000.00, 'Available'),
('202', 'VIP', 1000000.00, 'Available');

-- Table structure for `guests`
CREATE TABLE IF NOT EXISTS `guests` (
  `guest_id` INT(11) NOT NULL AUTO_INCREMENT,
  `name` VARCHAR(100) NOT NULL,
  `id_number` VARCHAR(50) NOT NULL UNIQUE,
  `phone_number` VARCHAR(20) NOT NULL,
  `email` VARCHAR(100) DEFAULT NULL,
  PRIMARY KEY (`guest_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Inserting sample data for `guests`
INSERT INTO `guests` (`name`, `id_number`, `phone_number`, `email`) VALUES
('Budi Santoso', '3276011234567890', '081234567890', 'budi.s@example.com'),
('Siti Aminah', '3276029876543210', '087654321098', 'siti.a@example.com');

-- Table structure for `users`
CREATE TABLE IF NOT EXISTS `users` (
  `user_id` INT(11) NOT NULL AUTO_INCREMENT,
  `username` VARCHAR(50) NOT NULL UNIQUE,
  `password` VARCHAR(255) NOT NULL,
  `role` ENUM('Admin', 'Employee') NOT NULL,
  PRIMARY KEY (`user_id`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Inserting sample data for `users`
-- Passwords are 'admin123' and 'employee123' (plain text for simplicity, in real app use hashed passwords)
INSERT INTO `users` (`username`, `password`, `role`) VALUES
('admin', 'admin123', 'Admin'),
('employee', 'employee123', 'Employee');

-- Table structure for `reservations`
CREATE TABLE IF NOT EXISTS `reservations` (
  `reservation_id` INT(11) NOT NULL AUTO_INCREMENT,
  `guest_id` INT(11) NOT NULL,
  `room_id` INT(11) NOT NULL,
  `check_in_date` DATE NOT NULL,
  `check_out_date` DATE NOT NULL,
  `total_price` DECIMAL(10, 2) NOT NULL,
  `reservation_status` ENUM('Pending', 'Confirmed', 'Cancelled', 'Completed') NOT NULL DEFAULT 'Pending',
  PRIMARY KEY (`reservation_id`),
  FOREIGN KEY (`guest_id`) REFERENCES `guests`(`guest_id`) ON DELETE CASCADE,
  FOREIGN KEY (`room_id`) REFERENCES `rooms`(`room_id`) ON DELETE CASCADE
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4;

-- Inserting sample data for `reservations`
-- Assuming guest_id 1 (Budi Santoso) and room_id 1 (Room 101)
INSERT INTO `reservations` (`guest_id`, `room_id`, `check_in_date`, `check_out_date`, `total_price`, `reservation_status`) VALUES
(1, 1, '2024-06-01', '2024-06-03', 1000000.00, 'Confirmed');
