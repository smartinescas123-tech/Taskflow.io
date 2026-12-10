-- TaskFlow - catálogos básicos
-- Ejecutar las migraciones en orden numérico.
SET NAMES utf8mb4;

CREATE TABLE `categoria` (
  `Cat_ID` int(11) NOT NULL,
  `Cat_Nombre` varchar(80) NOT NULL,
  `Cat_Descripcion` varchar(200) NOT NULL,
  `Cat_Activa` tinyint(1) NOT NULL,
  `Cat_Color` varchar(20) NOT NULL,
  `Cat_Icono` varchar(50) NOT NULL,
  `Cat_FechaCreacion` date NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
INSERT INTO `categoria` (`Cat_ID`, `Cat_Nombre`, `Cat_Descripcion`, `Cat_Activa`, `Cat_Color`, `Cat_Icono`, `Cat_FechaCreacion`) VALUES
(1, 'Estudio', 'Actividades relacionadas con el estudio', 1, '#3498DB', 'book', '2026-01-10'),
(2, 'Trabajo', 'Responsabilidades laborales', 1, '#E74C3C', 'briefcase', '2026-01-11'),
(3, 'Personal', 'Actividades personales', 1, '#2ECC71', 'user', '2026-01-12'),
(4, 'Desarrollo', 'Tareas de programacion y desarrollo', 1, '#9B59B6', 'code', '2026-01-13'),
(5, 'Investigacion', 'Actividades de investigacion', 1, '#F1C40F', 'search', '2026-01-14');

CREATE TABLE `etiqueta` (
  `Eti_ID` int(11) NOT NULL,
  `Eti_nombre` varchar(50) NOT NULL,
  `Eti_activa` tinyint(1) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
INSERT INTO `etiqueta` (`Eti_ID`, `Eti_nombre`, `Eti_activa`) VALUES
(1, 'Urgente', 1),
(2, 'Importante', 1),
(3, 'Pendiente', 1),
(4, 'En revision', 1),
(5, 'Finalizado', 1);
