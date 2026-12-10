-- TaskFlow - plantillas, tareas y relaciones
-- Ejecutar las migraciones en orden numérico.
SET NAMES utf8mb4;

CREATE TABLE `plantilla` (
  `Plan_ID` int(11) NOT NULL,
  `Usu_ID` int(11) NOT NULL,
  `Plan_nombre` varchar(100) NOT NULL,
  `Plan_descripcion` varchar(1000) NOT NULL,
  `Plan_prioridad` varchar(100) NOT NULL,
  `Plan_fechaCreacion` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
INSERT INTO `plantilla` (`Plan_ID`, `Usu_ID`, `Plan_nombre`, `Plan_descripcion`, `Plan_prioridad`, `Plan_fechaCreacion`) VALUES
(1, 1, 'Plan de estudio', 'Organizacion de actividades universitarias', 'Alta', '2026-01-10'),
(2, 2, 'Plan laboral', 'Organizacion de responsabilidades laborales', 'Media', '2026-01-11'),
(3, 3, 'Plan personal', 'Administracion de actividades personales', 'Baja', '2026-01-12'),
(4, 4, 'Plan de desarrollo', 'Organizacion de tareas de programacion', 'Alta', '2026-01-13'),
(5, 5, 'Plan de investigacion', 'Seguimiento de investigaciones', 'Media', '2026-01-14');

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

CREATE TABLE `etiquetausuario` (
  `EtiUsuPro_ID` int(11) NOT NULL,
  `UsuPro_ID` int(11) NOT NULL,
  `Eti_ID` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
INSERT INTO `etiquetausuario` (`EtiUsuPro_ID`, `UsuPro_ID`, `Eti_ID`) VALUES
(1, 1, 1),
(2, 2, 2),
(3, 3, 3),
(4, 4, 4),
(5, 5, 5);

CREATE TABLE `usuariotarea` (
  `TarUsu_ID` int(11) NOT NULL,
  `Tar_ID` int(11) NOT NULL,
  `Usu_ID` int(11) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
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
