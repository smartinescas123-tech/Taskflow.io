-- phpMyAdmin SQL Dump
-- version 5.2.3
-- https://www.phpmyadmin.net/
--
-- Servidor: 127.0.0.1
-- Tiempo de generación: 03-12-2026 a las 20:32:54
-- Versión del servidor: 10.11.19-MariaDB
-- Versión de PHP: 8.5.13

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Base de datos: `taskflow`
--

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `categoria`
--

CREATE TABLE `categoria` (
  `Cat_ID` int(11) NOT NULL,
  `Cat_Nombre` varchar(80) NOT NULL,
  `Cat_Descripcion` varchar(200) NOT NULL,
  `Cat_Activa` tinyint(1) NOT NULL,
  `Cat_Color` varchar(20) NOT NULL,
  `Cat_Icono` varchar(50) NOT NULL,
  `Cat_FechaCreacion` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `categoria`
--

INSERT INTO `categoria` (`Cat_ID`, `Cat_Nombre`, `Cat_Descripcion`, `Cat_Activa`, `Cat_Color`, `Cat_Icono`, `Cat_FechaCreacion`) VALUES
(1, 'Estudio', 'Actividades relacionadas con el estudio', 1, '#3498DB', 'book', '2026-01-10'),
(2, 'Trabajo', 'Responsabilidades laborales', 1, '#E74C3C', 'briefcase', '2026-01-11'),
(3, 'Personal', 'Actividades personales', 1, '#2ECC71', 'user', '2026-01-12'),
(4, 'Desarrollo', 'Tareas de programacion y desarrollo', 1, '#9B59B6', 'code', '2026-01-13'),
(5, 'Investigacion', 'Actividades de investigacion', 1, '#F1C40F', 'search', '2026-01-14');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `etiqueta`
--

CREATE TABLE `etiqueta` (
  `Eti_ID` int(11) NOT NULL,
  `Eti_nombre` varchar(50) NOT NULL,
  `Eti_activa` tinyint(1) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `etiqueta`
--

INSERT INTO `etiqueta` (`Eti_ID`, `Eti_nombre`, `Eti_activa`) VALUES
(1, 'Urgente', 1),
(2, 'Importante', 1),
(3, 'Pendiente', 1),
(4, 'En revision', 1),
(5, 'Finalizado', 1);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `etiquetausuario`
--

CREATE TABLE `etiquetausuario` (
  `EtiUsuPro_ID` int(11) NOT NULL,
  `UsuPro_ID` int(11) NOT NULL,
  `Eti_ID` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `etiquetausuario`
--

INSERT INTO `etiquetausuario` (`EtiUsuPro_ID`, `UsuPro_ID`, `Eti_ID`) VALUES
(1, 1, 1),
(2, 2, 2),
(3, 3, 3),
(4, 4, 4),
(5, 5, 5);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `plantilla`
--

CREATE TABLE `plantilla` (
  `Plan_ID` int(11) NOT NULL,
  `Usu_ID` int(11) NOT NULL,
  `Plan_nombre` varchar(100) NOT NULL,
  `Plan_descripcion` varchar(1000) NOT NULL,
  `Plan_prioridad` varchar(100) NOT NULL,
  `Plan_fechaCreacion` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `plantilla`
--

INSERT INTO `plantilla` (`Plan_ID`, `Usu_ID`, `Plan_nombre`, `Plan_descripcion`, `Plan_prioridad`, `Plan_fechaCreacion`) VALUES
(1, 1, 'Plan de estudio', 'Organizacion de actividades universitarias', 'Alta', '2026-01-10'),
(2, 2, 'Plan laboral', 'Organizacion de responsabilidades laborales', 'Media', '2026-01-11'),
(3, 3, 'Plan personal', 'Administracion de actividades personales', 'Baja', '2026-01-12'),
(4, 4, 'Plan de desarrollo', 'Organizacion de tareas de programacion', 'Alta', '2026-01-13'),
(5, 5, 'Plan de investigacion', 'Seguimiento de investigaciones', 'Media', '2026-01-14');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `proyecto`
--

CREATE TABLE `proyecto` (
  `Pro_nombre` varchar(100) NOT NULL,
  `Pro_fechacreacion` date DEFAULT NULL,
  `Pro_archivado` tinyint(1) NOT NULL,
  `Pro_descripcion` varchar(1000) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `proyecto`
--

INSERT INTO `proyecto` (`Pro_nombre`, `Pro_fechacreacion`, `Pro_archivado`, `Pro_descripcion`) VALUES
('AppFinanzas', '2026-02-10', 1, 'Aplicacion para administrar finanzas'),
('BibliotecaDigital', '2026-03-15', 1, 'Sistema de consulta bibliografica'),
('EcoVida', '2026-01-15', 1, 'Proyecto sobre sostenibilidad ambiental'),
('EduTech', '2026-02-01', 1, 'Plataforma de aprendizaje virtual'),
('FoodExpress', '2026-03-10', 1, 'Aplicacion de pedidos de comida'),
('GestorAcademico', '2026-04-01', 0, 'Administracion de actividades academicas'),
('InventarioPro', '2026-03-05', 1, 'Control de inventarios empresariales'),
('MarketPlus', '2026-02-05', 0, 'Sistema de gestion comercial'),
('ProyectoAntiguo', '2025-08-10', 1, 'Proyecto finalizado de prueba'),
('RedSocial', '2026-04-05', 0, 'Plataforma de interaccion social'),
('SeguridadWeb', '2026-04-15', 0, 'Sistema de seguridad para aplicaciones web'),
('SmartHome', '2026-03-01', 0, 'Sistema de automatizacion domestica'),
('TaskFlow', '2026-01-10', 1, 'Sistema de gestion de tareas personales'),
('TurismoApp', '2026-04-10', 0, 'Aplicacion de informacion turistica'),
('WebSalud', '2026-02-15', 1, 'Plataforma de servicios de salud');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `tarea`
--

CREATE TABLE `tarea` (
  `Tar_ID` int(11) NOT NULL,
  `Cat_ID` int(11) NOT NULL,
  `Plan_ID` int(11) NOT NULL,
  `Tar_titulo` varchar(100) NOT NULL,
  `Tar_descripcion` varchar(1000) NOT NULL,
  `Tar_prioridad` varchar(10) NOT NULL,
  `Tar_estado` varchar(20) NOT NULL,
  `Tar_fechaLimite` date NOT NULL,
  `Tar_fechaCreacion` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `tarea`
--

INSERT INTO `tarea` (`Tar_ID`, `Cat_ID`, `Plan_ID`, `Tar_titulo`, `Tar_descripcion`, `Tar_prioridad`, `Tar_estado`, `Tar_fechaLimite`, `Tar_fechaCreacion`) VALUES
(6, 2, 3, 'Agendar reunion', 'RedSocial', 'media', 'pendiente', '2026-12-21', '2026-11-16'),
(7, 4, 3, 'Diseñar interfaz', 'TurismoApp', 'baja', 'progreso', '2027-02-21', '2026-11-17'),
(8, 3, 3, 'Revisar presupuesto', 'SeguridadWeb', 'alta', 'revision', '2026-12-29', '2026-11-18'),
(9, 3, 3, 'Programar cita medica', 'General', 'media', 'completada', '2026-12-03', '2026-11-18'),
(10, 3, 3, 'Comprar mercado', 'TurismoApp', 'baja', 'progreso', '2026-12-20', '2026-11-15'),
(11, 3, 3, 'Preparar entrenamiento', 'General', 'alta', 'pendiente', '2027-01-23', '2026-11-17'),
(12, 1, 3, 'Leer libro', 'General', 'media', 'revision', '2026-12-05', '2026-11-18'),
(13, 2, 3, 'Organizar documentos', 'TurismoApp', 'media', 'revision', '2026-12-11', '2026-11-16'),
(14, 2, 3, 'Crear campaña', 'MarketPlus', 'media', 'revision', '2027-11-22', '2026-11-18'),
(15, 4, 3, 'Revisar equipos', 'SeguridadWeb', 'baja', 'completada', '2026-12-03', '2026-11-18');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `usuario`
--

CREATE TABLE `usuario` (
  `Usu_ID` int(11) NOT NULL,
  `Usu_nombre` varchar(50) NOT NULL,
  `Usu_apellido` varchar(50) NOT NULL,
  `Usu_correo` varchar(50) NOT NULL,
  `Usu_tipDoc` varchar(50) NOT NULL,
  `Usu_numDoc` varchar(50) NOT NULL,
  `Usu_estado` tinyint(1) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `usuario`
--

INSERT INTO `usuario` (`Usu_ID`, `Usu_nombre`, `Usu_apellido`, `Usu_correo`, `Usu_tipDoc`, `Usu_numDoc`, `Usu_estado`) VALUES
(1, 'Carlos', 'Rodriguez', 'carlos@gmail.com', 'CC', '1001001001', 0),
(2, 'Maria', 'Gonzalez', 'maria@gmail.com', 'CC', '1001001002', 0),
(3, 'Juan', 'Perez', 'juan@gmail.com', 'CC', '1001001003', 0),
(4, 'Laura', 'Martinez', 'laura@gmail.com', 'CC', '1001001004', 0),
(5, 'Andres', 'Lopez', 'andres@gmail.com', 'CC', '1001001005', 1),
(6, 'Sofia', 'Ramirez', 'sofia@gmail.com', 'CC', '1001001006', 1),
(7, 'Daniel', 'Torres', 'daniel@gmail.com', 'CC', '1001001007', 1),
(8, 'Valentina', 'Castro', 'valentina@gmail.com', 'CC', '1001001008', 1),
(9, 'Sebastian', 'Moreno', 'sebastian@gmail.com', 'CC', '1001001009', 1),
(10, 'Camila', 'Herrera', 'camila@gmail.com', 'CC', '1001001010', 1),
(11, 'David', 'Jimenez', 'david@gmail.com', 'CC', '1001001011', 1),
(12, 'Paula', 'Diaz', 'paula@gmail.com', 'CC', '1001001012', 1),
(13, 'Miguel', 'Rojas', 'miguel@gmail.com', 'CC', '1001001013', 1),
(14, 'Natalia', 'Vargas', 'natalia@gmail.com', 'CC', '1001001014', 0),
(15, 'Felipe', 'Mendoza', 'felipe@gmail.com', 'CC', '1001001015', 1),
(31, 'Wilmar', 'Tovar', 'wtovar@gmail.com', 'TI', '1010842014', 1),
(32, 'Juan', 'Padilla', 'jpadilla@gmail.com', 'CC', '64534523', 1),
(33, 'Carlos', 'España', 'cespana@gmail.com', 'CC', '63467745', 1),
(34, 'Sebastian', 'Martinez', 'smartinez@gmail.com', 'CC', '83563445', 1),
(35, 'Ricardo', 'Zuluaga', 'rzuluaga@gmail.com', 'CC', '125123563', 1);

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `usuarioproyecto`
--

CREATE TABLE `usuarioproyecto` (
  `UsuPro_ID` int(11) NOT NULL,
  `Usu_ID` int(11) NOT NULL,
  `Pro_nombre` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `usuarioproyecto`
--

INSERT INTO `usuarioproyecto` (`UsuPro_ID`, `Usu_ID`, `Pro_nombre`) VALUES
(5, 5, 'AppFinanzas'),
(10, 10, 'BibliotecaDigital'),
(2, 2, 'EcoVida'),
(3, 3, 'EduTech'),
(9, 9, 'FoodExpress'),
(11, 11, 'GestorAcademico'),
(8, 8, 'InventarioPro'),
(4, 4, 'MarketPlus'),
(14, 14, 'ProyectoAntiguo'),
(12, 12, 'RedSocial'),
(15, 15, 'SeguridadWeb'),
(7, 7, 'SmartHome'),
(1, 1, 'TaskFlow'),
(13, 13, 'TurismoApp'),
(6, 6, 'WebSalud');

-- --------------------------------------------------------

--
-- Estructura de tabla para la tabla `usuariotarea`
--

CREATE TABLE `usuariotarea` (
  `TarUsu_ID` int(11) NOT NULL,
  `Tar_ID` int(11) NOT NULL,
  `Usu_ID` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;

--
-- Volcado de datos para la tabla `usuariotarea`
--

INSERT INTO `usuariotarea` (`TarUsu_ID`, `Tar_ID`, `Usu_ID`) VALUES
(6, 6, 6),
(16, 6, 31),
(7, 7, 7),
(8, 8, 8),
(17, 8, 12),
(9, 9, 9),
(10, 10, 10),
(18, 10, 35),
(11, 11, 11),
(12, 12, 12),
(19, 12, 33),
(13, 13, 13),
(20, 13, 33),
(21, 14, 5),
(14, 14, 14),
(22, 15, 11),
(15, 15, 15);

--
-- Índices para tablas volcadas
--

--
-- Indices de la tabla `categoria`
--
ALTER TABLE `categoria`
  ADD PRIMARY KEY (`Cat_ID`);

--
-- Indices de la tabla `etiqueta`
--
ALTER TABLE `etiqueta`
  ADD PRIMARY KEY (`Eti_ID`);

--
-- Indices de la tabla `etiquetausuario`
--
ALTER TABLE `etiquetausuario`
  ADD PRIMARY KEY (`EtiUsuPro_ID`),
  ADD KEY `UsuPro_ID` (`UsuPro_ID`,`Eti_ID`),
  ADD KEY `etiquetausuario_ibfk_1` (`Eti_ID`);

--
-- Indices de la tabla `plantilla`
--
ALTER TABLE `plantilla`
  ADD PRIMARY KEY (`Plan_ID`),
  ADD KEY `Usu_ID` (`Usu_ID`);

--
-- Indices de la tabla `proyecto`
--
ALTER TABLE `proyecto`
  ADD PRIMARY KEY (`Pro_nombre`);

--
-- Indices de la tabla `tarea`
--
ALTER TABLE `tarea`
  ADD PRIMARY KEY (`Tar_ID`),
  ADD KEY `Cat_ID` (`Cat_ID`),
  ADD KEY `Plan_ID` (`Plan_ID`);

--
-- Indices de la tabla `usuario`
--
ALTER TABLE `usuario`
  ADD PRIMARY KEY (`Usu_ID`),
  ADD UNIQUE KEY `Usu_correo` (`Usu_correo`),
  ADD UNIQUE KEY `Usu_numDoc` (`Usu_numDoc`);

--
-- Indices de la tabla `usuarioproyecto`
--
ALTER TABLE `usuarioproyecto`
  ADD PRIMARY KEY (`UsuPro_ID`),
  ADD KEY `Pro_nombre` (`Pro_nombre`,`Usu_ID`),
  ADD KEY `UsuPro_Usu_FK` (`Usu_ID`);

--
-- Indices de la tabla `usuariotarea`
--
ALTER TABLE `usuariotarea`
  ADD PRIMARY KEY (`TarUsu_ID`),
  ADD KEY `Tar_ID` (`Tar_ID`,`Usu_ID`),
  ADD KEY `TarUsu_Usu_FK` (`Usu_ID`);

--
-- AUTO_INCREMENT de las tablas volcadas
--

--
-- AUTO_INCREMENT de la tabla `categoria`
--
ALTER TABLE `categoria`
  MODIFY `Cat_ID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=16;

--
-- AUTO_INCREMENT de la tabla `etiqueta`
--
ALTER TABLE `etiqueta`
  MODIFY `Eti_ID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=16;

--
-- AUTO_INCREMENT de la tabla `etiquetausuario`
--
ALTER TABLE `etiquetausuario`
  MODIFY `EtiUsuPro_ID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=16;

--
-- AUTO_INCREMENT de la tabla `plantilla`
--
ALTER TABLE `plantilla`
  MODIFY `Plan_ID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=16;

--
-- AUTO_INCREMENT de la tabla `tarea`
--
ALTER TABLE `tarea`
  MODIFY `Tar_ID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=16;

--
-- AUTO_INCREMENT de la tabla `usuario`
--
ALTER TABLE `usuario`
  MODIFY `Usu_ID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=36;

--
-- AUTO_INCREMENT de la tabla `usuarioproyecto`
--
ALTER TABLE `usuarioproyecto`
  MODIFY `UsuPro_ID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=16;

--
-- AUTO_INCREMENT de la tabla `usuariotarea`
--
ALTER TABLE `usuariotarea`
  MODIFY `TarUsu_ID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=23;

--
-- Restricciones para tablas volcadas
--

--
-- Filtros para la tabla `etiquetausuario`
--
ALTER TABLE `etiquetausuario`
  ADD CONSTRAINT `etiquetausuario_ibfk_1` FOREIGN KEY (`Eti_ID`) REFERENCES `etiqueta` (`Eti_ID`) ON UPDATE CASCADE,
  ADD CONSTRAINT `etiquetausuario_ibfk_2` FOREIGN KEY (`UsuPro_ID`) REFERENCES `usuarioproyecto` (`UsuPro_ID`) ON UPDATE CASCADE;

--
-- Filtros para la tabla `plantilla`
--
ALTER TABLE `plantilla`
  ADD CONSTRAINT `Plan_Usu_FK` FOREIGN KEY (`Usu_ID`) REFERENCES `usuario` (`Usu_ID`) ON UPDATE CASCADE;

--
-- Filtros para la tabla `tarea`
--
ALTER TABLE `tarea`
  ADD CONSTRAINT `Tar_Cat_FK` FOREIGN KEY (`Cat_ID`) REFERENCES `categoria` (`Cat_ID`) ON UPDATE CASCADE,
  ADD CONSTRAINT `Tar_Plan_FK` FOREIGN KEY (`Plan_ID`) REFERENCES `plantilla` (`Plan_ID`) ON UPDATE CASCADE;

--
-- Filtros para la tabla `usuarioproyecto`
--
ALTER TABLE `usuarioproyecto`
  ADD CONSTRAINT `UsuPro_Pro_FK` FOREIGN KEY (`Pro_nombre`) REFERENCES `proyecto` (`Pro_nombre`) ON UPDATE CASCADE,
  ADD CONSTRAINT `UsuPro_Usu_FK` FOREIGN KEY (`Usu_ID`) REFERENCES `usuario` (`Usu_ID`) ON UPDATE CASCADE;

--
-- Filtros para la tabla `usuariotarea`
--
ALTER TABLE `usuariotarea`
  ADD CONSTRAINT `TarUsu_Tar_FK` FOREIGN KEY (`Tar_ID`) REFERENCES `tarea` (`Tar_ID`) ON UPDATE CASCADE,
  ADD CONSTRAINT `TarUsu_Usu_FK` FOREIGN KEY (`Usu_ID`) REFERENCES `usuario` (`Usu_ID`) ON UPDATE CASCADE;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
