-- MySQL dump 10.13  Distrib 8.0.46, for Win64 (x86_64)
--
-- Host: localhost    Database: training_institute_db
-- ------------------------------------------------------
-- Server version	8.0.46

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!50503 SET NAMES utf8 */;
/*!40103 SET @OLD_TIME_ZONE=@@TIME_ZONE */;
/*!40103 SET TIME_ZONE='+00:00' */;
/*!40014 SET @OLD_UNIQUE_CHECKS=@@UNIQUE_CHECKS, UNIQUE_CHECKS=0 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;
/*!40111 SET @OLD_SQL_NOTES=@@SQL_NOTES, SQL_NOTES=0 */;

--
-- Table structure for table `batch`
--

DROP TABLE IF EXISTS `batch`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `batch` (
  `batch_id` bigint NOT NULL AUTO_INCREMENT,
  `batch_code` varchar(30) COLLATE utf8mb4_unicode_ci NOT NULL,
  `course_id` bigint NOT NULL,
  `trainer_id` bigint NOT NULL,
  `start_date` date NOT NULL,
  `end_date` date NOT NULL,
  `mode` enum('Offline','Online','Hybrid') COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT 'Offline',
  `capacity` int NOT NULL,
  `status` enum('Scheduled','Ongoing','Completed','Cancelled') COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT 'Scheduled',
  PRIMARY KEY (`batch_id`),
  UNIQUE KEY `uq_batch_code` (`batch_code`),
  KEY `fk_batch_course` (`course_id`),
  KEY `fk_batch_trainer` (`trainer_id`),
  CONSTRAINT `fk_batch_course` FOREIGN KEY (`course_id`) REFERENCES `course` (`course_id`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `fk_batch_trainer` FOREIGN KEY (`trainer_id`) REFERENCES `trainer` (`trainer_id`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `chk_batch_capacity` CHECK ((`capacity` > 0)),
  CONSTRAINT `chk_batch_dates` CHECK ((`end_date` >= `start_date`))
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `batch`
--

LOCK TABLES `batch` WRITE;
/*!40000 ALTER TABLE `batch` DISABLE KEYS */;
INSERT INTO `batch` VALUES (1,'BCH-2026-01',1,1,'2026-12-01','2027-02-28','Offline',2,'Ongoing'),(2,'BCH-2026-02',2,3,'2026-12-10','2027-02-15','Hybrid',15,'Ongoing'),(3,'BCH-2026-03',4,3,'2027-01-10','2027-02-20','Online',20,'Scheduled');
/*!40000 ALTER TABLE `batch` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `course`
--

DROP TABLE IF EXISTS `course`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `course` (
  `course_id` bigint NOT NULL AUTO_INCREMENT,
  `course_code` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL,
  `title` varchar(150) COLLATE utf8mb4_unicode_ci NOT NULL,
  `category` varchar(80) COLLATE utf8mb4_unicode_ci NOT NULL,
  `duration_hours` int NOT NULL,
  `fee` decimal(10,2) NOT NULL,
  `description` text COLLATE utf8mb4_unicode_ci,
  `active` tinyint(1) NOT NULL DEFAULT '1',
  PRIMARY KEY (`course_id`),
  UNIQUE KEY `uq_course_code` (`course_code`),
  CONSTRAINT `chk_course_duration` CHECK ((`duration_hours` > 0)),
  CONSTRAINT `chk_course_fee` CHECK ((`fee` >= 0))
) ENGINE=InnoDB AUTO_INCREMENT=7 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `course`
--

LOCK TABLES `course` WRITE;
/*!40000 ALTER TABLE `course` DISABLE KEYS */;
INSERT INTO `course` VALUES (1,'CRS-101','Full Stack Java with Spring Boot & Angular','Software Development',120,18500.00,'End-to-end web development using Java, Spring Boot REST APIs, MySQL, and Angular.',1),(2,'CRS-102','Python for Data Analysis','Data Science',80,14000.00,'Hands-on data wrangling, visualization, and basic statistics with Python and Pandas.',1),(3,'CRS-103','Cloud Fundamentals (AWS & DevOps)','Cloud & DevOps',60,12000.00,'Core cloud concepts, CI/CD pipelines, Docker containers, and deployment workflows.',1),(4,'CRS-104','SQL & Relational Database Design','Database',40,8500.00,'ER modeling, normalization, indexing, and complex SQL queries using MySQL.',1),(6,'CRS-105','Cloud Basics','Cloud & Dev0ps',40,70000.00,'',1);
/*!40000 ALTER TABLE `course` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `enrolment`
--

DROP TABLE IF EXISTS `enrolment`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `enrolment` (
  `enrolment_id` bigint NOT NULL AUTO_INCREMENT,
  `student_id` bigint NOT NULL,
  `batch_id` bigint NOT NULL,
  `enrolment_date` date NOT NULL,
  `status` enum('Enrolled','Waitlisted','Completed','Withdrawn') COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT 'Enrolled',
  `attendance_percentage` decimal(5,2) NOT NULL DEFAULT '0.00',
  `remarks` varchar(255) COLLATE utf8mb4_unicode_ci DEFAULT NULL,
  PRIMARY KEY (`enrolment_id`),
  KEY `idx_enrolment_batch_status` (`batch_id`,`status`),
  KEY `idx_enrolment_student_batch` (`student_id`,`batch_id`),
  CONSTRAINT `fk_enrolment_batch` FOREIGN KEY (`batch_id`) REFERENCES `batch` (`batch_id`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `fk_enrolment_student` FOREIGN KEY (`student_id`) REFERENCES `student` (`student_id`) ON DELETE RESTRICT ON UPDATE CASCADE,
  CONSTRAINT `chk_attendance_range` CHECK (((`attendance_percentage` >= 0.00) and (`attendance_percentage` <= 100.00)))
) ENGINE=InnoDB AUTO_INCREMENT=8 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `enrolment`
--

LOCK TABLES `enrolment` WRITE;
/*!40000 ALTER TABLE `enrolment` DISABLE KEYS */;
INSERT INTO `enrolment` VALUES (1,1,1,'2026-11-15','Enrolled',92.50,'Strong participation in lab sessions'),(2,2,1,'2026-11-16','Enrolled',88.00,'Consistent attendance'),(3,3,1,'2026-11-18','Waitlisted',0.00,'Batch full; added to waitlist'),(4,3,2,'2026-11-20','Enrolled',95.00,'Joined hybrid batch'),(5,4,2,'2026-11-21','Enrolled',80.00,'Missed first intro class'),(6,5,3,'2026-12-01','Withdrawn',0.00,'Withdrew due to schedule conflict');
/*!40000 ALTER TABLE `enrolment` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `student`
--

DROP TABLE IF EXISTS `student`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `student` (
  `student_id` bigint NOT NULL AUTO_INCREMENT,
  `student_code` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL,
  `full_name` varchar(120) COLLATE utf8mb4_unicode_ci NOT NULL,
  `email` varchar(150) COLLATE utf8mb4_unicode_ci NOT NULL,
  `phone` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL,
  `qualification` varchar(100) COLLATE utf8mb4_unicode_ci NOT NULL,
  `registration_date` date NOT NULL,
  `status` enum('Active','Inactive','Graduated') COLLATE utf8mb4_unicode_ci NOT NULL DEFAULT 'Active',
  PRIMARY KEY (`student_id`),
  UNIQUE KEY `uq_student_code` (`student_code`),
  UNIQUE KEY `uq_student_email` (`email`)
) ENGINE=InnoDB AUTO_INCREMENT=6 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `student`
--

LOCK TABLES `student` WRITE;
/*!40000 ALTER TABLE `student` DISABLE KEYS */;
INSERT INTO `student` VALUES (1,'STU-1001','Ananya Sharma','ananya.sharma@example.com','9123456701','B.E. Computer Science','2026-11-01','Active'),(2,'STU-1002','Rohan Verma','rohan.verma@example.com','9123456702','BCA','2026-11-03','Active'),(3,'STU-1003','Sneha Kulkarni','sneha.kulkarni@example.com','9123456703','B.Tech IT','2026-11-05','Active'),(4,'STU-1004','Vikram Patel','vikram.patel@example.com','9123456704','MCA','2026-11-10','Active'),(5,'STU-1005','Divya Menon','divya.menon@example.com','9123456705','B.Sc Computer Science','2026-11-12','Active');
/*!40000 ALTER TABLE `student` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `trainer`
--

DROP TABLE IF EXISTS `trainer`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `trainer` (
  `trainer_id` bigint NOT NULL AUTO_INCREMENT,
  `trainer_code` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL,
  `full_name` varchar(120) COLLATE utf8mb4_unicode_ci NOT NULL,
  `email` varchar(150) COLLATE utf8mb4_unicode_ci NOT NULL,
  `phone` varchar(20) COLLATE utf8mb4_unicode_ci NOT NULL,
  `expertise` varchar(150) COLLATE utf8mb4_unicode_ci NOT NULL,
  `active` tinyint(1) NOT NULL DEFAULT '1',
  PRIMARY KEY (`trainer_id`),
  UNIQUE KEY `uq_trainer_code` (`trainer_code`),
  UNIQUE KEY `uq_trainer_email` (`email`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `trainer`
--

LOCK TABLES `trainer` WRITE;
/*!40000 ALTER TABLE `trainer` DISABLE KEYS */;
INSERT INTO `trainer` VALUES (1,'TRN-001','Arjun Mehta','arjun.mehta@institute.edu','9876543210','Java, Spring Boot, Microservices',1),(2,'TRN-002','Priya Nair','priya.nair@institute.edu','9876543211','Angular, TypeScript, Frontend Architecture',1),(3,'TRN-003','Karthik Rao','karthik.rao@institute.edu','9876543212','Python, SQL, Data Analytics',1);
/*!40000 ALTER TABLE `trainer` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-28  0:37:25
