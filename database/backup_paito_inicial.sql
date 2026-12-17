CREATE DATABASE  IF NOT EXISTS `paito_eventos_worsepaid` /*!40100 DEFAULT CHARACTER SET utf8mb4 COLLATE utf8mb4_general_ci */ /*!80016 DEFAULT ENCRYPTION='N' */;
USE `paito_eventos_worsepaid`;
-- MySQL dump 10.13  Distrib 8.0.46, for Win64 (x86_64)
--
-- Host: tb3c1k.h.filess.io    Database: paito_eventos_worsepaid
-- ------------------------------------------------------
-- Server version	8.0.36-28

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
-- Table structure for table `administradores`
--

DROP TABLE IF EXISTS `administradores`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `administradores` (
  `id_usuario` int NOT NULL,
  `codigo_admin` varchar(50) COLLATE utf8mb4_general_ci NOT NULL,
  `fecha_creacion` date NOT NULL,
  PRIMARY KEY (`id_usuario`),
  UNIQUE KEY `UK5ei86bt0lnvd1y708ekf4mp1y` (`codigo_admin`),
  CONSTRAINT `FK28dj1ai3f8gnqhjuns8dnamrp` FOREIGN KEY (`id_usuario`) REFERENCES `usuarios` (`id_usuario`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `artistas`
--

DROP TABLE IF EXISTS `artistas`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `artistas` (
  `id_usuario` int NOT NULL AUTO_INCREMENT,
  `calificacion_promedio` decimal(3,2) DEFAULT NULL,
  `ciudad` varchar(100) COLLATE utf8mb4_general_ci NOT NULL,
  `descripcion` text COLLATE utf8mb4_general_ci,
  `experiencia` varchar(550) COLLATE utf8mb4_general_ci NOT NULL,
  `nombre_artistico` varchar(150) COLLATE utf8mb4_general_ci NOT NULL,
  `tipo_artista` enum('AGRUPACION','BANDA','DJ','ORQUESTA','SOLISTA') COLLATE utf8mb4_general_ci NOT NULL,
  `verificado` bit(1) NOT NULL,
  PRIMARY KEY (`id_usuario`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `calificaciones`
--

DROP TABLE IF EXISTS `calificaciones`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `calificaciones` (
  `id_calificacion` int NOT NULL AUTO_INCREMENT,
  `comentario` text COLLATE utf8mb4_general_ci,
  `fecha` date NOT NULL,
  `puntuacion` tinyint NOT NULL,
  `id_artista` int NOT NULL,
  `id_cliente` int NOT NULL,
  PRIMARY KEY (`id_calificacion`),
  KEY `FKldd2nbnjiyom22osdmtk2h21p` (`id_artista`),
  KEY `FK88n332yo47jqv1tbtp2d584a4` (`id_cliente`),
  CONSTRAINT `FK88n332yo47jqv1tbtp2d584a4` FOREIGN KEY (`id_cliente`) REFERENCES `clientes` (`id_usuario`),
  CONSTRAINT `FKldd2nbnjiyom22osdmtk2h21p` FOREIGN KEY (`id_artista`) REFERENCES `artistas` (`id_usuario`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `clientes`
--

DROP TABLE IF EXISTS `clientes`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `clientes` (
  `id_usuario` int NOT NULL,
  `ciudad` varchar(100) COLLATE utf8mb4_general_ci NOT NULL,
  `direccion` varchar(100) COLLATE utf8mb4_general_ci NOT NULL,
  `fecha_creacion` date NOT NULL,
  PRIMARY KEY (`id_usuario`),
  CONSTRAINT `FKf6u564o4dprnq7uln5gjvidp3` FOREIGN KEY (`id_usuario`) REFERENCES `usuarios` (`id_usuario`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `contrataciones`
--

DROP TABLE IF EXISTS `contrataciones`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `contrataciones` (
  `id_solicitud` int NOT NULL,
  `estado_contratacion` enum('DISPUTA','EN_PROCESO','FINALIZADO','PAGADO') COLLATE utf8mb4_general_ci NOT NULL,
  `fecha_contratacion` date NOT NULL,
  `monto_final` decimal(38,2) NOT NULL,
  `id_artista` int NOT NULL,
  `id_cliente` int NOT NULL,
  PRIMARY KEY (`id_solicitud`),
  KEY `FKhqyoj982xv9lt102sxaddg5r2` (`id_artista`),
  KEY `FKavyalctbdnglqjdefm2s69h8m` (`id_cliente`),
  CONSTRAINT `FK1ixu8n5017ru9dhbhchsa3oe7` FOREIGN KEY (`id_solicitud`) REFERENCES `solicitudes` (`id_solicitud`),
  CONSTRAINT `FKavyalctbdnglqjdefm2s69h8m` FOREIGN KEY (`id_cliente`) REFERENCES `clientes` (`id_usuario`),
  CONSTRAINT `FKhqyoj982xv9lt102sxaddg5r2` FOREIGN KEY (`id_artista`) REFERENCES `artistas` (`id_usuario`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `ofertas`
--

DROP TABLE IF EXISTS `ofertas`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `ofertas` (
  `id_oferta` int NOT NULL AUTO_INCREMENT,
  `estado_oferta` enum('ACEPTADA','ANULADA','PENDIENTE','RECHAZADA') COLLATE utf8mb4_general_ci NOT NULL,
  `fecha_oferta` date NOT NULL,
  `mensaje` text COLLATE utf8mb4_general_ci NOT NULL,
  `valor_oferta` decimal(38,2) NOT NULL,
  `id_artista` int DEFAULT NULL,
  `id_solicitud` int NOT NULL,
  PRIMARY KEY (`id_oferta`),
  KEY `FKrynccg3te9in7lejoh1bgn1et` (`id_artista`),
  KEY `FK2uq59wosui48t0a2dl04qsv8o` (`id_solicitud`),
  CONSTRAINT `FK2uq59wosui48t0a2dl04qsv8o` FOREIGN KEY (`id_solicitud`) REFERENCES `solicitudes` (`id_solicitud`),
  CONSTRAINT `FKrynccg3te9in7lejoh1bgn1et` FOREIGN KEY (`id_artista`) REFERENCES `artistas` (`id_usuario`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `paquetes`
--

DROP TABLE IF EXISTS `paquetes`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `paquetes` (
  `id_paquete` int NOT NULL AUTO_INCREMENT,
  `activo` bit(1) NOT NULL,
  `cantidad_max_publico` smallint DEFAULT NULL,
  `descripcion` text COLLATE utf8mb4_general_ci,
  `duracion_hora` decimal(3,1) NOT NULL,
  `incluye_sonido` bit(1) NOT NULL,
  `nombre` varchar(100) COLLATE utf8mb4_general_ci NOT NULL,
  `precio` decimal(38,2) NOT NULL,
  `id_artista` int NOT NULL,
  PRIMARY KEY (`id_paquete`),
  KEY `FK700ysmfhf2qjrx1xt6j9indmi` (`id_artista`),
  CONSTRAINT `FK700ysmfhf2qjrx1xt6j9indmi` FOREIGN KEY (`id_artista`) REFERENCES `artistas` (`id_usuario`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `solicitudes`
--

DROP TABLE IF EXISTS `solicitudes`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `solicitudes` (
  `id_solicitud` int NOT NULL AUTO_INCREMENT,
  `cantidad_asistentes` int NOT NULL,
  `ciudad` varchar(100) COLLATE utf8mb4_general_ci NOT NULL,
  `descripcion` text COLLATE utf8mb4_general_ci NOT NULL,
  `direccion` varchar(255) COLLATE utf8mb4_general_ci NOT NULL,
  `estado_solicitud` enum('ACEPTADA','CANCELADA','FINALIZADA','PENDIENTE','RECHAZADA') COLLATE utf8mb4_general_ci NOT NULL,
  `fecha_creacion` date NOT NULL,
  `fecha_evento` date NOT NULL,
  `hora_fin` time(6) NOT NULL,
  `hora_inicio` time(6) NOT NULL,
  `presupuesto` decimal(38,2) NOT NULL,
  `titulo` varchar(150) COLLATE utf8mb4_general_ci NOT NULL,
  `id_cliente` int NOT NULL,
  PRIMARY KEY (`id_solicitud`),
  KEY `FKgeghfpk55kwn0ubpijl6w8wfp` (`id_cliente`),
  CONSTRAINT `FKgeghfpk55kwn0ubpijl6w8wfp` FOREIGN KEY (`id_cliente`) REFERENCES `clientes` (`id_usuario`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;

--
-- Table structure for table `usuarios`
--

DROP TABLE IF EXISTS `usuarios`;
/*!40101 SET @saved_cs_client     = @@character_set_client */;
/*!50503 SET character_set_client = utf8mb4 */;
CREATE TABLE `usuarios` (
  `id_usuario` int NOT NULL AUTO_INCREMENT,
  `apellido` varchar(100) COLLATE utf8mb4_general_ci NOT NULL,
  `correo` varchar(150) COLLATE utf8mb4_general_ci NOT NULL,
  `estado_usuario` enum('ACTIVO','ELIMINADO','SUSPENDIDO') COLLATE utf8mb4_general_ci NOT NULL,
  `fecha_registro` date NOT NULL,
  `foto_perfil` varchar(255) COLLATE utf8mb4_general_ci DEFAULT NULL,
  `nombre` varchar(100) COLLATE utf8mb4_general_ci NOT NULL,
  `password` varchar(255) COLLATE utf8mb4_general_ci NOT NULL,
  `telefono` varchar(20) COLLATE utf8mb4_general_ci DEFAULT NULL,
  PRIMARY KEY (`id_usuario`),
  UNIQUE KEY `UKcdmw5hxlfj78uf4997i3qyyw5` (`correo`)
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
/*!40101 SET character_set_client = @saved_cs_client */;
/*!40103 SET TIME_ZONE=@OLD_TIME_ZONE */;

/*!40101 SET SQL_MODE=@OLD_SQL_MODE */;
/*!40014 SET FOREIGN_KEY_CHECKS=@OLD_FOREIGN_KEY_CHECKS */;
/*!40014 SET UNIQUE_CHECKS=@OLD_UNIQUE_CHECKS */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
/*!40111 SET SQL_NOTES=@OLD_SQL_NOTES */;

-- Dump completed on 2026-12-17 13:28:10
