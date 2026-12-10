-- TaskFlow - índices, claves primarias, autoincrementos y claves foráneas
-- Ejecutar después de las migraciones 01 a 04.
SET NAMES utf8mb4;

ALTER TABLE `categoria`
  ADD PRIMARY KEY (`Cat_ID`);
ALTER TABLE `etiqueta`
  ADD PRIMARY KEY (`Eti_ID`);
ALTER TABLE `etiquetausuario`
  ADD PRIMARY KEY (`EtiUsuPro_ID`),
  ADD KEY `UsuPro_ID` (`UsuPro_ID`,`Eti_ID`),
  ADD KEY `etiquetausuario_ibfk_1` (`Eti_ID`);
ALTER TABLE `plantilla`
  ADD PRIMARY KEY (`Plan_ID`),
  ADD KEY `Usu_ID` (`Usu_ID`);
ALTER TABLE `proyecto`
  ADD PRIMARY KEY (`Pro_nombre`);
ALTER TABLE `tarea`
  ADD PRIMARY KEY (`Tar_ID`),
  ADD KEY `Cat_ID` (`Cat_ID`),
  ADD KEY `Plan_ID` (`Plan_ID`);
ALTER TABLE `usuario`
  ADD PRIMARY KEY (`Usu_ID`),
  ADD UNIQUE KEY `Usu_correo` (`Usu_correo`),
  ADD UNIQUE KEY `Usu_numDoc` (`Usu_numDoc`);
ALTER TABLE `usuarioproyecto`
  ADD PRIMARY KEY (`UsuPro_ID`),
  ADD KEY `Pro_nombre` (`Pro_nombre`,`Usu_ID`),
  ADD KEY `UsuPro_Usu_FK` (`Usu_ID`);
ALTER TABLE `usuariotarea`
  ADD PRIMARY KEY (`TarUsu_ID`),
  ADD KEY `Tar_ID` (`Tar_ID`,`Usu_ID`),
  ADD KEY `TarUsu_Usu_FK` (`Usu_ID`);
ALTER TABLE `categoria`
  MODIFY `Cat_ID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=16;
ALTER TABLE `etiqueta`
  MODIFY `Eti_ID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=16;
ALTER TABLE `etiquetausuario`
  MODIFY `EtiUsuPro_ID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=16;
ALTER TABLE `plantilla`
  MODIFY `Plan_ID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=16;
ALTER TABLE `tarea`
  MODIFY `Tar_ID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=16;
ALTER TABLE `usuario`
  MODIFY `Usu_ID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=36;
ALTER TABLE `usuarioproyecto`
  MODIFY `UsuPro_ID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=16;
ALTER TABLE `usuariotarea`
  MODIFY `TarUsu_ID` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=23;
ALTER TABLE `etiquetausuario`
  ADD CONSTRAINT `etiquetausuario_ibfk_1` FOREIGN KEY (`Eti_ID`) REFERENCES `etiqueta` (`Eti_ID`) ON UPDATE CASCADE,
  ADD CONSTRAINT `etiquetausuario_ibfk_2` FOREIGN KEY (`UsuPro_ID`) REFERENCES `usuarioproyecto` (`UsuPro_ID`) ON UPDATE CASCADE;
ALTER TABLE `plantilla`
  ADD CONSTRAINT `Plan_Usu_FK` FOREIGN KEY (`Usu_ID`) REFERENCES `usuario` (`Usu_ID`) ON UPDATE CASCADE;
ALTER TABLE `tarea`
  ADD CONSTRAINT `Tar_Cat_FK` FOREIGN KEY (`Cat_ID`) REFERENCES `categoria` (`Cat_ID`) ON UPDATE CASCADE,
  ADD CONSTRAINT `Tar_Plan_FK` FOREIGN KEY (`Plan_ID`) REFERENCES `plantilla` (`Plan_ID`) ON UPDATE CASCADE;
ALTER TABLE `usuarioproyecto`
  ADD CONSTRAINT `UsuPro_Pro_FK` FOREIGN KEY (`Pro_nombre`) REFERENCES `proyecto` (`Pro_nombre`) ON UPDATE CASCADE,
  ADD CONSTRAINT `UsuPro_Usu_FK` FOREIGN KEY (`Usu_ID`) REFERENCES `usuario` (`Usu_ID`) ON UPDATE CASCADE;
ALTER TABLE `usuariotarea`
  ADD CONSTRAINT `TarUsu_Tar_FK` FOREIGN KEY (`Tar_ID`) REFERENCES `tarea` (`Tar_ID`) ON UPDATE CASCADE,
  ADD CONSTRAINT `TarUsu_Usu_FK` FOREIGN KEY (`Usu_ID`) REFERENCES `usuario` (`Usu_ID`) ON UPDATE CASCADE;
