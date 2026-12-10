-- TaskFlow - proyectos y asignaciones
-- Ejecutar las migraciones en orden numérico.
SET NAMES utf8mb4;

CREATE TABLE `proyecto` (
  `Pro_nombre` varchar(100) NOT NULL,
  `Pro_fechacreacion` date DEFAULT NULL,
  `Pro_archivado` tinyint(1) NOT NULL,
  `Pro_descripcion` varchar(1000) DEFAULT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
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

CREATE TABLE `usuarioproyecto` (
  `UsuPro_ID` int(11) NOT NULL,
  `Usu_ID` int(11) NOT NULL,
  `Pro_nombre` varchar(100) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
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
