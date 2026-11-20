-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1:3308
-- Generation Time: Nov 20, 2026 at 06:48 PM
-- Server version: 9.1.0
-- PHP Version: 8.3.14

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `mothercare_db`
--

-- --------------------------------------------------------

--
-- Table structure for table `admin`
--

DROP TABLE IF EXISTS `admin`;
CREATE TABLE IF NOT EXISTS `admin` (
  `admin_id` int NOT NULL AUTO_INCREMENT,
  `user_id` int DEFAULT NULL,
  PRIMARY KEY (`admin_id`),
  UNIQUE KEY `user_id` (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `admin`
--

INSERT INTO `admin` (`admin_id`, `user_id`) VALUES
(1, NULL);

-- --------------------------------------------------------

--
-- Table structure for table `appointment`
--

DROP TABLE IF EXISTS `appointment`;
CREATE TABLE IF NOT EXISTS `appointment` (
  `appointment_id` int NOT NULL AUTO_INCREMENT,
  `appointment_date` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `appointment_time` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `doctor_id` int NOT NULL,
  `mother_id` int NOT NULL,
  `reason` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `status` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`appointment_id`),
  KEY `fk_appointment_mother` (`mother_id`),
  KEY `fk_appointment_doctor` (`doctor_id`)
) ENGINE=InnoDB AUTO_INCREMENT=11 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `appointment`
--

INSERT INTO `appointment` (`appointment_id`, `appointment_date`, `appointment_time`, `doctor_id`, `mother_id`, `reason`, `status`) VALUES
(1, '2026-10-10', '10:00 AM', 1, 1, 'Routine pregnancy checkup', 'SCHEDULED'),
(6, '2026-10-25', '09:00 AM', 1, 2, 'Blood Pressure and Weight Monitoring', 'Pending'),
(7, '2026-10-25', '09:00 AM', 1, 2, 'Routine Antenatal Check-up', 'Pending');

-- --------------------------------------------------------

--
-- Table structure for table `article`
--

DROP TABLE IF EXISTS `article`;
CREATE TABLE IF NOT EXISTS `article` (
  `article_id` int NOT NULL AUTO_INCREMENT,
  `admin_id` int NOT NULL,
  `content` text COLLATE utf8mb4_unicode_ci,
  `created_at` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `image_url` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `title` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`article_id`),
  KEY `fk_article_admin` (`admin_id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `article`
--

INSERT INTO `article` (`article_id`, `admin_id`, `content`, `created_at`, `image_url`, `title`) VALUES
(1, 1, 'Important information about maintaining a healthy pregnancy.', '2026-10-01', 'pregnancy.jpg', 'Healthy Pregnancy Tips');

-- --------------------------------------------------------

--
-- Table structure for table `baby_growth`
--

DROP TABLE IF EXISTS `baby_growth`;
CREATE TABLE IF NOT EXISTS `baby_growth` (
  `growth_id` int NOT NULL AUTO_INCREMENT,
  `length` double DEFAULT NULL,
  `notes` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `pregnancy_id` int NOT NULL,
  `week` int DEFAULT NULL,
  `weight` double DEFAULT NULL,
  PRIMARY KEY (`growth_id`),
  KEY `fk_baby_growth_pregnancy` (`pregnancy_id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `baby_growth`
--

INSERT INTO `baby_growth` (`growth_id`, `length`, `notes`, `pregnancy_id`, `week`, `weight`) VALUES
(1, 22.5, 'Normal fetal growth', 1, 18, 0.25);

-- --------------------------------------------------------

--
-- Table structure for table `diagnosis`
--

DROP TABLE IF EXISTS `diagnosis`;
CREATE TABLE IF NOT EXISTS `diagnosis` (
  `diagnosis_id` int NOT NULL AUTO_INCREMENT,
  `appointment_id` int NOT NULL,
  `diagnosis` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `diagnosis_date` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `doctor_id` int NOT NULL,
  `notes` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`diagnosis_id`),
  KEY `fk_diagnosis_appointment` (`appointment_id`),
  KEY `fk_diagnosis_doctor` (`doctor_id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `diagnosis`
--

INSERT INTO `diagnosis` (`diagnosis_id`, `appointment_id`, `diagnosis`, `diagnosis_date`, `doctor_id`, `notes`) VALUES
(1, 1, 'Normal pregnancy', '2026-10-10', 1, 'No major complications detected.');

-- --------------------------------------------------------

--
-- Table structure for table `doctor`
--

DROP TABLE IF EXISTS `doctor`;
CREATE TABLE IF NOT EXISTS `doctor` (
  `doctor_id` int NOT NULL AUTO_INCREMENT,
  `specialization` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `user_id` int DEFAULT NULL,
  PRIMARY KEY (`doctor_id`),
  UNIQUE KEY `UK_3q0j5r6i4e9k3afhypo6uljph` (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `doctor`
--

INSERT INTO `doctor` (`doctor_id`, `specialization`, `user_id`) VALUES
(1, 'Obstetrics and Gynaecology', 7),
(3, 'Obstetrics and Gynaecology', 9);

-- --------------------------------------------------------

--
-- Table structure for table `exercise_plan`
--

DROP TABLE IF EXISTS `exercise_plan`;
CREATE TABLE IF NOT EXISTS `exercise_plan` (
  `exercise_id` int NOT NULL AUTO_INCREMENT,
  `admin_id` int NOT NULL,
  `title` varchar(255) NOT NULL,
  `description` text,
  `image_url` varchar(255) DEFAULT NULL,
  `created_at` varchar(255) DEFAULT NULL,
  PRIMARY KEY (`exercise_id`),
  KEY `fk_exercise_plan_admin` (`admin_id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;

--
-- Dumping data for table `exercise_plan`
--

INSERT INTO `exercise_plan` (`exercise_id`, `admin_id`, `title`, `description`, `image_url`, `created_at`) VALUES
(1, 1, 'Prenatal Yoga & Breathing', 'Gentle stretching and breathing exercises designed for the first and second trimesters to relieve lower back pain and enhance relaxation.', 'https://images.unsplash.com/photo-1544367567-0f2fcb009e0b', '2026-10-01'),
(2, 1, 'Pelvic Floor (Kegel) Strengthening', 'Simple daily Kegel exercises to strengthen pelvic muscles, supporting comfortable carrying and smoother delivery.', 'https://images.unsplash.com/photo-1518611012118-696072aa579a', '2026-10-01'),
(3, 1, 'Low-Impact Walking Routine', 'A safe 20-minute daily walking routine that improves cardiovascular circulation and reduces gestational swelling.', 'https://images.unsplash.com/photo-1476480862126-209bfaa8edc8', '2026-10-01');

-- --------------------------------------------------------

--
-- Table structure for table `feedback`
--

DROP TABLE IF EXISTS `feedback`;
CREATE TABLE IF NOT EXISTS `feedback` (
  `feedback_id` int NOT NULL AUTO_INCREMENT,
  `created_at` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `message` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `mother_id` int NOT NULL,
  `rating` int DEFAULT NULL,
  PRIMARY KEY (`feedback_id`),
  KEY `fk_feedback_mother` (`mother_id`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `feedback`
--

INSERT INTO `feedback` (`feedback_id`, `created_at`, `message`, `mother_id`, `rating`) VALUES
(1, '2026-10-01', 'The MotherCare service is very helpful.', 1, 5),
(2, '2026-10-06', 'Great test feedback from Python', 1, 5),
(4, '2026-10-06', '[General Feedback] vhyih gfdtvuh ctgyuhgy yfyvdyhibvvxxdx', 2, 4),
(5, '2026-10-21', 'Test', 2, 5);

-- --------------------------------------------------------

--
-- Table structure for table `health_record`
--

DROP TABLE IF EXISTS `health_record`;
CREATE TABLE IF NOT EXISTS `health_record` (
  `health_id` int NOT NULL AUTO_INCREMENT,
  `blood_pressure` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `blood_sugar` double DEFAULT NULL,
  `notes` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `pregnancy_id` int NOT NULL,
  `record_date` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `water_intake` double DEFAULT NULL,
  `weight` double DEFAULT NULL,
  PRIMARY KEY (`health_id`),
  KEY `fk_health_record_pregnancy` (`pregnancy_id`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `health_record`
--

INSERT INTO `health_record` (`health_id`, `blood_pressure`, `blood_sugar`, `notes`, `pregnancy_id`, `record_date`, `water_intake`, `weight`) VALUES
(1, '120/80', 95, 'Mother is in good condition.', 1, '2026-10-01', 2.5, 62.5),
(2, '120/80 mmHg', NULL, 'Logged water intake +250ml', 1, '2026-10-05', 2.05, NULL),
(3, '120/80 mmHg', NULL, 'Logged water intake +250ml', 1, '2026-10-05', 2.3, NULL),
(4, '120/80 mmHg', NULL, 'Logged water intake +250ml', 1, '2026-10-05', 2.55, NULL),
(5, '120/80 mmHg', NULL, 'Logged water intake +250ml', 1, '2026-10-05', 2.8, NULL),
(6, '120/82', 82, 'bauiana  auoajagaiaj', 2, '2026-10-06', 1.8, 68);

-- --------------------------------------------------------

--
-- Table structure for table `home_visit`
--

DROP TABLE IF EXISTS `home_visit`;
CREATE TABLE IF NOT EXISTS `home_visit` (
  `visit_id` int NOT NULL AUTO_INCREMENT,
  `advice` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `assignment_id` int NOT NULL,
  `observations` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `pregnancy_progress` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `visit_date` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`visit_id`),
  KEY `fk_home_visit_assignment` (`assignment_id`)
) ENGINE=InnoDB AUTO_INCREMENT=5 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `home_visit`
--

INSERT INTO `home_visit` (`visit_id`, `advice`, `assignment_id`, `observations`, `pregnancy_progress`, `visit_date`) VALUES
(1, 'Take sufficient rest and drink enough water.', 1, 'Mother is feeling well.', 'Normal pregnancy progress', '2026-10-02'),
(2, 'gausbisbb', 1, 'hajbsubz', '🚨 Completed - High Risk Follow-up Required', '2026-10-05'),
(3, 'bsibsu', 1, 'bsugsuj', 'Scheduled Home Visit', '2026-10-05'),
(4, 'bsisns', 1, 'bsjnsbs', 'Scheduled Home Visit', '2026-11-20');

-- --------------------------------------------------------

--
-- Table structure for table `medical_report`
--

DROP TABLE IF EXISTS `medical_report`;
CREATE TABLE IF NOT EXISTS `medical_report` (
  `report_id` int NOT NULL AUTO_INCREMENT,
  `doctor_id` int NOT NULL,
  `mother_id` int NOT NULL,
  `report_file` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `report_title` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `upload_date` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`report_id`),
  KEY `fk_medical_report_doctor` (`doctor_id`),
  KEY `fk_medical_report_mother` (`mother_id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `medical_report`
--

INSERT INTO `medical_report` (`report_id`, `doctor_id`, `mother_id`, `report_file`, `report_title`, `upload_date`) VALUES
(1, 1, 1, 'pregnancy_report.pdf', 'Pregnancy Medical Report', '2026-10-01');

-- --------------------------------------------------------

--
-- Table structure for table `midwife`
--

DROP TABLE IF EXISTS `midwife`;
CREATE TABLE IF NOT EXISTS `midwife` (
  `midwife_id` int NOT NULL AUTO_INCREMENT,
  `area` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `user_id` int DEFAULT NULL,
  PRIMARY KEY (`midwife_id`),
  UNIQUE KEY `UK_lj282ltlv8ygx8oyyyevk3gr` (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `midwife`
--

INSERT INTO `midwife` (`midwife_id`, `area`, `user_id`) VALUES
(1, 'Negombo', 2),
(2, 'Negombo', 4),
(3, 'Negombo', 10);

-- --------------------------------------------------------

--
-- Table structure for table `midwife_profile`
--

DROP TABLE IF EXISTS `midwife_profile`;
CREATE TABLE IF NOT EXISTS `midwife_profile` (
  `midwife_id` int NOT NULL AUTO_INCREMENT,
  `user_id` int NOT NULL,
  PRIMARY KEY (`midwife_id`),
  KEY `fk_midwife_profile_user` (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `midwife_profile`
--

INSERT INTO `midwife_profile` (`midwife_id`, `user_id`) VALUES
(1, 2),
(2, 4),
(3, 10);

-- --------------------------------------------------------

--
-- Table structure for table `mother_assignment`
--

DROP TABLE IF EXISTS `mother_assignment`;
CREATE TABLE IF NOT EXISTS `mother_assignment` (
  `assignment_id` int NOT NULL AUTO_INCREMENT,
  `assigned_date` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `midwife_id` int NOT NULL,
  `mother_id` int NOT NULL,
  `status` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`assignment_id`),
  KEY `fk_assignment_midwife` (`midwife_id`),
  KEY `fk_assignment_mother` (`mother_id`)
) ENGINE=InnoDB AUTO_INCREMENT=13 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `mother_assignment`
--

INSERT INTO `mother_assignment` (`assignment_id`, `assigned_date`, `midwife_id`, `mother_id`, `status`) VALUES
(1, '2026-10-01', 1, 1, 'ACTIVE'),
(2, '2026-10-01', 1, 4, 'ACTIVE'),
(3, '2026-10-01', 2, 4, 'ACTIVE'),
(4, '2026-10-01', 1, 5, 'ACTIVE'),
(5, '2026-10-01', 2, 5, 'ACTIVE'),
(6, '2026-10-01', 2, 1, 'ACTIVE'),
(7, '2026-10-01', 1, 2, 'ACTIVE'),
(8, '2026-10-01', 2, 2, 'ACTIVE'),
(9, '2026-10-01', 1, 3, 'ACTIVE'),
(10, '2026-10-01', 2, 3, 'ACTIVE'),
(11, '2026-10-01', 1, 6, 'ACTIVE'),
(12, '2026-10-01', 2, 6, 'ACTIVE');

-- --------------------------------------------------------

--
-- Table structure for table `notification`
--

DROP TABLE IF EXISTS `notification`;
CREATE TABLE IF NOT EXISTS `notification` (
  `notification_id` int NOT NULL AUTO_INCREMENT,
  `created_at` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `is_read` bit(1) DEFAULT NULL,
  `message` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `mother_id` int NOT NULL,
  `title` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `type` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`notification_id`),
  KEY `fk_notification_mother` (`mother_id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `notification`
--

INSERT INTO `notification` (`notification_id`, `created_at`, `is_read`, `message`, `mother_id`, `title`, `type`) VALUES
(1, '2026-10-01', b'0', 'Your pregnancy appointment is scheduled.', 1, 'Appointment Reminder', 'APPOINTMENT');

-- --------------------------------------------------------

--
-- Table structure for table `nutrition_guide`
--

DROP TABLE IF EXISTS `nutrition_guide`;
CREATE TABLE IF NOT EXISTS `nutrition_guide` (
  `nutrition_id` int NOT NULL AUTO_INCREMENT,
  `admin_id` int NOT NULL,
  `created_at` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `description` text COLLATE utf8mb4_unicode_ci,
  `image_url` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `title` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`nutrition_id`),
  KEY `fk_nutrition_guide_admin` (`admin_id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `nutrition_guide`
--

INSERT INTO `nutrition_guide` (`nutrition_id`, `admin_id`, `created_at`, `description`, `image_url`, `title`) VALUES
(1, 1, '2026-10-01', 'A balanced diet is important during pregnancy. Include fruits, vegetables, protein and sufficient water.', 'nutrition.jpg', 'Pregnancy Nutrition Guide');

-- --------------------------------------------------------

--
-- Table structure for table `pregnancy`
--

DROP TABLE IF EXISTS `pregnancy`;
CREATE TABLE IF NOT EXISTS `pregnancy` (
  `pregnancy_id` int NOT NULL AUTO_INCREMENT,
  `current_week` int DEFAULT NULL,
  `due_date` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `mother_id` int NOT NULL,
  `start_date` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `status` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`pregnancy_id`),
  KEY `fk_pregnancy_mother` (`mother_id`)
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `pregnancy`
--

INSERT INTO `pregnancy` (`pregnancy_id`, `current_week`, `due_date`, `mother_id`, `start_date`, `status`) VALUES
(1, 28, '2027-03-08', 1, '2026-06-01', 'NORMAL'),
(2, 28, '2026-12-29', 2, '2026-03-24', 'NORMAL'),
(3, 28, '2027-01-06', 4, '2026-04-01', 'NORMAL'),
(4, 28, '2027-01-06', 5, '2026-04-01', 'NORMAL'),
(5, 28, '2027-01-06', 3, '2026-04-01', 'NORMAL'),
(6, 28, '2027-01-06', 6, '2026-04-01', 'NORMAL');

-- --------------------------------------------------------

--
-- Table structure for table `pregnant_mother`
--

DROP TABLE IF EXISTS `pregnant_mother`;
CREATE TABLE IF NOT EXISTS `pregnant_mother` (
  `mother_id` int NOT NULL AUTO_INCREMENT,
  `user_id` int DEFAULT NULL,
  PRIMARY KEY (`mother_id`),
  UNIQUE KEY `UK_geffmglpapp5xch6dplsdxybv` (`user_id`)
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `pregnant_mother`
--

INSERT INTO `pregnant_mother` (`mother_id`, `user_id`) VALUES
(4, 3),
(5, 5),
(1, 8),
(2, 11),
(3, 12),
(6, 13),
(7, 14);

-- --------------------------------------------------------

--
-- Table structure for table `prescription`
--

DROP TABLE IF EXISTS `prescription`;
CREATE TABLE IF NOT EXISTS `prescription` (
  `prescription_id` int NOT NULL AUTO_INCREMENT,
  `diagnosis_id` int NOT NULL,
  `dosage` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `duration` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `frequency` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `medicine_name` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`prescription_id`),
  KEY `fk_prescription_diagnosis` (`diagnosis_id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `prescription`
--

INSERT INTO `prescription` (`prescription_id`, `diagnosis_id`, `dosage`, `duration`, `frequency`, `medicine_name`) VALUES
(1, 1, '1 tablet', '7 days', 'Once daily', 'Folic Acid');

-- --------------------------------------------------------

--
-- Table structure for table `reminder`
--

DROP TABLE IF EXISTS `reminder`;
CREATE TABLE IF NOT EXISTS `reminder` (
  `reminder_id` int NOT NULL AUTO_INCREMENT,
  `mother_id` int NOT NULL,
  `prescription_id` int DEFAULT NULL,
  `reminder_date` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `reminder_time` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `status` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `type` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`reminder_id`),
  KEY `fk_reminder_mother` (`mother_id`),
  KEY `fk_reminder_prescription` (`prescription_id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `reminder`
--

INSERT INTO `reminder` (`reminder_id`, `mother_id`, `prescription_id`, `reminder_date`, `reminder_time`, `status`, `type`) VALUES
(1, 1, 1, '2026-10-11', '08:00 AM', 'PENDING', 'MEDICINE');

-- --------------------------------------------------------

--
-- Table structure for table `user`
--

DROP TABLE IF EXISTS `user`;
CREATE TABLE IF NOT EXISTS `user` (
  `user_id` int NOT NULL AUTO_INCREMENT,
  `address` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `created_at` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `date_of_birth` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `email` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL,
  `name` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL,
  `password` varchar(255) COLLATE utf8mb4_unicode_ci NOT NULL,
  `phone` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `role` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`user_id`),
  UNIQUE KEY `UK_ob8kqyqqgmefl0aco34akdtpe` (`email`)
) ENGINE=InnoDB AUTO_INCREMENT=15 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `user`
--

INSERT INTO `user` (`user_id`, `address`, `created_at`, `date_of_birth`, `email`, `name`, `password`, `phone`, `role`) VALUES
(1, 'Negombo, Sri Lanka', '2026-09-30', '1995-05-15', 'test@gmail.com', 'Test User', '123456', '0771234567', 'MOTHER'),
(2, 'Negombo, Sri Lanka', '2026-10-01', '1995-05-15', 'midwife.user@gmail.com', 'Nimal Perera', '123456', '0771000001', 'MIDWIFE'),
(3, '42/B,Maduwa,Balapitiya', '2026-10-01', '2004.06.06', 'rithmirasara30@gmail.com', 'Rithmi Rasara', '123456', '060337685', 'MOTHER'),
(4, 'Negombo, Sri Lanka', '2026-09-30', NULL, 'midwife@gmail.com', 'Nadeesha Fernando', '123456', '0773333333', 'MIDWIFE'),
(5, 'Wawulugala,Galle', '2026-10-01', '2002.0312', 'rithmirasara3@gmail.com', 'Ravishani Dilhara', '123456', '0753365894', 'MOTHER'),
(7, NULL, '2026-10-01', NULL, 'doctor@gmail.com', 'Dr. Kasun Perera', '123456', '0772222222', 'DOCTOR'),
(8, 'Negombo, Sri Lanka', '2026-10-01', '1998-08-20', 'mother@mothercare.com', 'Sanduni Perera', 'mother123', '0774444444', 'MOTHER'),
(9, '', '2026-10-01', NULL, 'doctor2@gmail.com', 'Dr. Kasun Perera', '123456', '0772222222', 'DOCTOR'),
(10, '', '2026-10-01', NULL, 'midwife2@gmail.com', 'Nadeesha Fernando', '123456', '0773333333', 'MIDWIFE'),
(11, 'Negombo, Sri Lanka', '2026-10-01', '1998-08-20', 'mother@gmail.com', 'Sanduni Perera', '123456', '0774444444', 'MOTHER'),
(12, 'Negombo, Sri Lanka', '2026-10-01', '1998-08-20', 'mother2@gmail.com.com', 'Sanduni Perera', '123456', '0774444444', 'MOTHER'),
(13, 'Test City', '2026-10-21', '1995-05-15', 'testreg@mothercare.com', 'Test Reg Mother', 'password123', '0771234567', 'MOTHER'),
(14, 'Maduwa,Balapitiya', '2026-11-20', '2011-11-01', 'rithmirasara69@gmail.com', 'Rithmi Rasara', '$2a$10$lplAi34mOZJiu16X/t9KWORCbi6jIpE1eGzCbfDlJuEtCN2Cg4mh2', '0765532465', 'MOTHER');

-- --------------------------------------------------------

--
-- Table structure for table `vaccination`
--

DROP TABLE IF EXISTS `vaccination`;
CREATE TABLE IF NOT EXISTS `vaccination` (
  `vaccination_id` int NOT NULL AUTO_INCREMENT,
  `mother_id` int NOT NULL,
  `next_date` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `status` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `vaccination_date` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  `vaccine_name` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`vaccination_id`),
  KEY `fk_vaccination_mother` (`mother_id`)
) ENGINE=InnoDB AUTO_INCREMENT=2 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `vaccination`
--

INSERT INTO `vaccination` (`vaccination_id`, `mother_id`, `next_date`, `status`, `vaccination_date`, `vaccine_name`) VALUES
(1, 1, '2026-11-01', 'COMPLETED', '2026-10-01', 'Tetanus Vaccine');

--
-- Constraints for dumped tables
--

--
-- Constraints for table `admin`
--
ALTER TABLE `admin`
  ADD CONSTRAINT `fk_admin_user` FOREIGN KEY (`user_id`) REFERENCES `user` (`user_id`) ON DELETE SET NULL;

--
-- Constraints for table `appointment`
--
ALTER TABLE `appointment`
  ADD CONSTRAINT `fk_appointment_doctor` FOREIGN KEY (`doctor_id`) REFERENCES `doctor` (`doctor_id`),
  ADD CONSTRAINT `fk_appointment_mother` FOREIGN KEY (`mother_id`) REFERENCES `pregnant_mother` (`mother_id`);

--
-- Constraints for table `article`
--
ALTER TABLE `article`
  ADD CONSTRAINT `fk_article_admin` FOREIGN KEY (`admin_id`) REFERENCES `admin` (`admin_id`);

--
-- Constraints for table `baby_growth`
--
ALTER TABLE `baby_growth`
  ADD CONSTRAINT `fk_baby_growth_pregnancy` FOREIGN KEY (`pregnancy_id`) REFERENCES `pregnancy` (`pregnancy_id`);

--
-- Constraints for table `diagnosis`
--
ALTER TABLE `diagnosis`
  ADD CONSTRAINT `fk_diagnosis_appointment` FOREIGN KEY (`appointment_id`) REFERENCES `appointment` (`appointment_id`),
  ADD CONSTRAINT `fk_diagnosis_doctor` FOREIGN KEY (`doctor_id`) REFERENCES `doctor` (`doctor_id`);

--
-- Constraints for table `doctor`
--
ALTER TABLE `doctor`
  ADD CONSTRAINT `FK9roto9ydtnjfkixvexq5vxyl5` FOREIGN KEY (`user_id`) REFERENCES `user` (`user_id`);

--
-- Constraints for table `exercise_plan`
--
ALTER TABLE `exercise_plan`
  ADD CONSTRAINT `fk_exercise_plan_admin` FOREIGN KEY (`admin_id`) REFERENCES `admin` (`admin_id`) ON DELETE CASCADE;

--
-- Constraints for table `feedback`
--
ALTER TABLE `feedback`
  ADD CONSTRAINT `fk_feedback_mother` FOREIGN KEY (`mother_id`) REFERENCES `pregnant_mother` (`mother_id`);

--
-- Constraints for table `health_record`
--
ALTER TABLE `health_record`
  ADD CONSTRAINT `fk_health_record_pregnancy` FOREIGN KEY (`pregnancy_id`) REFERENCES `pregnancy` (`pregnancy_id`);

--
-- Constraints for table `home_visit`
--
ALTER TABLE `home_visit`
  ADD CONSTRAINT `fk_home_visit_assignment` FOREIGN KEY (`assignment_id`) REFERENCES `mother_assignment` (`assignment_id`);

--
-- Constraints for table `medical_report`
--
ALTER TABLE `medical_report`
  ADD CONSTRAINT `fk_medical_report_doctor` FOREIGN KEY (`doctor_id`) REFERENCES `doctor` (`doctor_id`),
  ADD CONSTRAINT `fk_medical_report_mother` FOREIGN KEY (`mother_id`) REFERENCES `pregnant_mother` (`mother_id`);

--
-- Constraints for table `midwife`
--
ALTER TABLE `midwife`
  ADD CONSTRAINT `FK5ki6mjkdfinca1nikekh75kan` FOREIGN KEY (`user_id`) REFERENCES `user` (`user_id`);

--
-- Constraints for table `midwife_profile`
--
ALTER TABLE `midwife_profile`
  ADD CONSTRAINT `fk_midwife_profile_user` FOREIGN KEY (`user_id`) REFERENCES `user` (`user_id`);

--
-- Constraints for table `mother_assignment`
--
ALTER TABLE `mother_assignment`
  ADD CONSTRAINT `fk_assignment_midwife` FOREIGN KEY (`midwife_id`) REFERENCES `midwife` (`midwife_id`),
  ADD CONSTRAINT `fk_assignment_mother` FOREIGN KEY (`mother_id`) REFERENCES `pregnant_mother` (`mother_id`);

--
-- Constraints for table `notification`
--
ALTER TABLE `notification`
  ADD CONSTRAINT `fk_notification_mother` FOREIGN KEY (`mother_id`) REFERENCES `pregnant_mother` (`mother_id`);

--
-- Constraints for table `nutrition_guide`
--
ALTER TABLE `nutrition_guide`
  ADD CONSTRAINT `fk_nutrition_guide_admin` FOREIGN KEY (`admin_id`) REFERENCES `admin` (`admin_id`);

--
-- Constraints for table `pregnancy`
--
ALTER TABLE `pregnancy`
  ADD CONSTRAINT `fk_pregnancy_mother` FOREIGN KEY (`mother_id`) REFERENCES `pregnant_mother` (`mother_id`);

--
-- Constraints for table `pregnant_mother`
--
ALTER TABLE `pregnant_mother`
  ADD CONSTRAINT `FK4slyr9xlcdra04dis59iviaj1` FOREIGN KEY (`user_id`) REFERENCES `user` (`user_id`);

--
-- Constraints for table `prescription`
--
ALTER TABLE `prescription`
  ADD CONSTRAINT `fk_prescription_diagnosis` FOREIGN KEY (`diagnosis_id`) REFERENCES `diagnosis` (`diagnosis_id`);

--
-- Constraints for table `reminder`
--
ALTER TABLE `reminder`
  ADD CONSTRAINT `fk_reminder_mother` FOREIGN KEY (`mother_id`) REFERENCES `pregnant_mother` (`mother_id`),
  ADD CONSTRAINT `fk_reminder_prescription` FOREIGN KEY (`prescription_id`) REFERENCES `prescription` (`prescription_id`);

--
-- Constraints for table `vaccination`
--
ALTER TABLE `vaccination`
  ADD CONSTRAINT `fk_vaccination_mother` FOREIGN KEY (`mother_id`) REFERENCES `pregnant_mother` (`mother_id`);
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
