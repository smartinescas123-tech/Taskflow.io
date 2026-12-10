-- TaskFlow - usuarios y datos iniciales
-- Ejecutar las migraciones en orden numérico.
SET NAMES utf8mb4;

CREATE TABLE `usuario` (
  `Usu_ID` int(11) NOT NULL,
  `Usu_nombre` varchar(50) NOT NULL,
  `Usu_apellido` varchar(50) NOT NULL,
  `Usu_correo` varchar(50) NOT NULL,
  `Usu_tipDoc` varchar(50) NOT NULL,
  `Usu_numDoc` varchar(50) NOT NULL,
  `Usu_estado` tinyint(1) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_general_ci;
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
