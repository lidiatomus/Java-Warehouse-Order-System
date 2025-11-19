CREATE DATABASE  IF NOT EXISTS `pt_database` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_0900_ai_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `pt_database`;
-- MySQL dump 10.13  Distrib 8.0.42, for Win64 (x86_64)
--
-- Host: localhost    Database: pt_database
-- ------------------------------------------------------
-- Server version	8.0.42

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
-- Table structure for table `client`
--

DROP TABLE IF EXISTS `client`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `client` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(100) NOT NULL,
  `address` varchar(255) NOT NULL,
  `email` varchar(100) NOT NULL,
  `phoneNumber` varchar(20) DEFAULT NULL,
  `cnp` varchar(13) DEFAULT NULL,
  `cif` varchar(10) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=20 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `client`
--

LOCK TABLES `client` WRITE;
/*!40000 ALTER TABLE `client` DISABLE KEYS */;
INSERT INTO `client` VALUES (1,'Ana Popescu','Str. Libertatii 45, Cluj-Napoca','ana.popescu@gmail.com','+40740123456','2980523345678',NULL),(2,'rrrr','rrr','yyyy@gmail.com','+40364123456',NULL,NULL),(3,'Ion Ionescu','Str. Avram Iancu 32, Cluj','ion.ionescu@yahoo.com','+40745111222','1961101223344',NULL),(4,'SC Alpha Software','Str. Republicii 20, Cluj','contact@alpha-soft.ro','+40364000000',NULL,'RO99887766'),(5,'Maria Radu','Str. Memorandumului 15, Cluj','maria.radu@gmail.com','+40760112233','2940712345678',NULL),(6,'lidia','str llll','lidia@gmail.com','+40760112233','6030508902345',NULL),(7,'Andrei Dumitru','Str. Paris 10, Cluj','andrei.dumitru@mail.com','+40742123456','1980512001122',NULL),(8,'SC Construct Plus','Str. Fabricii 99, Cluj','office@constructplus.ro','+40364111999',NULL,'RO77665544'),(9,'darius','str gggg','darius@gmail.com','+40760112233','2990812345555',NULL),(10,'hhhh','str fff','hhh@hh.ro','+40759452288','2990812345552',NULL),(13,'llll','llll','lll@lll.com','+40364222222',NULL,NULL),(15,'lidia','str tttt','lidia@gmail.com','+40759021156','6030502235598',NULL);
/*!40000 ALTER TABLE `client` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `log`
--

DROP TABLE IF EXISTS `log`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `log` (
  `orderId` int NOT NULL,
  `clientName` varchar(100) DEFAULT NULL,
  `productName` varchar(100) DEFAULT NULL,
  `quantity` int DEFAULT NULL,
  `totalPrice` double DEFAULT NULL,
  PRIMARY KEY (`orderId`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `log`
--

LOCK TABLES `log` WRITE;
/*!40000 ALTER TABLE `log` DISABLE KEYS */;
INSERT INTO `log` VALUES (0,'lidia','Laptop Lenovo ThinkPad',8,38400),(20,'llll','casti cu fir',1,56);
/*!40000 ALTER TABLE `log` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `orders`
--

DROP TABLE IF EXISTS `orders`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `orders` (
  `id` int NOT NULL AUTO_INCREMENT,
  `orderDate` date NOT NULL,
  `deliveryDate` date DEFAULT NULL,
  `status` varchar(20) NOT NULL,
  `paymentMethod` varchar(20) NOT NULL,
  `deliveryAddress` varchar(255) NOT NULL,
  `clientId` int NOT NULL,
  `productId` int NOT NULL,
  `quantity` int NOT NULL,
  PRIMARY KEY (`id`),
  KEY `clientId` (`clientId`),
  KEY `productId` (`productId`),
  CONSTRAINT `orders_ibfk_1` FOREIGN KEY (`clientId`) REFERENCES `client` (`id`),
  CONSTRAINT `orders_ibfk_2` FOREIGN KEY (`productId`) REFERENCES `product` (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=21 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `orders`
--

LOCK TABLES `orders` WRITE;
/*!40000 ALTER TABLE `orders` DISABLE KEYS */;
INSERT INTO `orders` VALUES (1,'2025-05-12','2025-05-15','Pending','Card','Str. Libertatii 45, Cluj-Napoca',1,1,1),(2,'2025-05-11','2025-05-13','Shipped','Cash','Bd. Muncii 12, Cluj-Napoca',2,3,2),(3,'2025-05-10','2025-05-12','Delivered','Card','Str. Avram Iancu 32, Cluj',3,2,1),(4,'2025-05-09','2025-05-11','Cancelled','Cash','Str. Republicii 20, Cluj',4,5,1),(5,'2025-05-08','2025-05-10','Delivered','Card','Str. Memorandumului 15, Cluj',5,7,3),(6,'2025-05-07','2025-05-09','Shipped','Card','Str. Eroilor 5, Cluj',6,4,2),(7,'2025-05-06','2025-05-08','Pending','Cash','Str. Paris 10, Cluj',7,9,1),(8,'2025-05-05','2025-05-07','Delivered','Card','Str. Fabricii 99, Cluj',8,10,2),(9,'2025-05-04','2025-05-06','Pending','Card','Str. Horea 88, Cluj',9,6,1),(10,'2025-05-03','2025-05-05','Shipped','Cash','Str. Agricultorilor 7, Cluj',10,8,4),(11,'2025-05-13','2025-05-15','Pending','Card','Str. Fabricii 99, Cluj',8,4,1),(12,'2025-05-13','2025-05-15','Pending','Card','Str. Libertatii 45, Cluj-Napoca',1,1,2),(13,'2025-05-14','2025-05-16','Pending','Card','str tttt',15,1,8),(14,'2025-05-14','2025-05-16','Pending','Card','Str. Libertatii 45, Cluj-Napoca',1,2,2),(15,'2025-05-14','2025-05-16','Pending','Card','Str. Libertatii 45, Cluj-Napoca',1,5,1),(16,'2025-05-14','2025-05-16','Pending','Card','Str. Libertatii 45, Cluj-Napoca',1,7,2),(17,'2025-05-14','2025-05-16','Pending','Card','Str. Libertatii 45, Cluj-Napoca',1,1,1),(18,'2025-05-14','2025-05-16','Pending','Card','llll',13,2,2),(19,'2025-05-15','2025-05-17','Pending','Card','str tttt',15,12,1),(20,'2025-05-15','2025-05-17','Pending','Card','llll',13,10,1);
/*!40000 ALTER TABLE `orders` ENABLE KEYS */;
UNLOCK TABLES;

--
-- Table structure for table `product`
--

DROP TABLE IF EXISTS `product`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `product` (
  `id` int NOT NULL AUTO_INCREMENT,
  `name` varchar(100) NOT NULL,
  `description` text,
  `price` double NOT NULL,
  `stock` int NOT NULL,
  `category` varchar(50) DEFAULT NULL,
  PRIMARY KEY (`id`)
) ENGINE=InnoDB AUTO_INCREMENT=16 DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_0900_ai_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Dumping data for table `product`
--

LOCK TABLES `product` WRITE;
/*!40000 ALTER TABLE `product` DISABLE KEYS */;
INSERT INTO `product` VALUES (1,'Laptop Lenovo ThinkPad','Business laptop with 16GB RAM, 512GB SSD',4800,21,'Electronics'),(2,'Smartphone Samsung Galaxy','Android smartphone, 128GB storage',3200,11,'Electronics'),(3,'Mouse Wireless Logitech','Ergonomic mouse',130.5,50,'Accessories'),(4,'Mechanical Keyboard','RGB backlit mechanical keyboard',450,19,'Accessories'),(5,'Office Chair','Comfortable chair with lumbar support',700,11,'Furniture'),(6,'HD Monitor 27\"','Full HD 1080p LED monitor',950,18,'Electronics'),(7,'USB-C Hub','7-in-1 USB-C hub with HDMI and USB ports',250,38,'Accessories'),(8,'External HDD 1TB','1TB USB 3.0 external hard drive',350,30,'Storage'),(9,'Laser Printer','Compact laser printer with WiFi',1200,8,'Electronics'),(10,'casti cu fir','',56,19,''),(12,'laptop','idk',500,14,'ELECTRONICS');
/*!40000 ALTER TABLE `product` ENABLE KEYS */;
UNLOCK TABLES;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2025-05-15 14:57:39
