# TaskFlow - Guía de 25 commits para GitHub

Los paquetes ZIP están organizados en cinco grupos de cinco commits. Cada ZIP contiene solamente los archivos que corresponden a ese commit; extrae su contenido sobre la carpeta raíz del proyecto y luego realiza el commit indicado.

**Orden:** Grupo 1 (base de datos), Grupo 2 (configuración y entidades), Grupo 3 (persistencia y servicios), Grupo 4 (API REST), Grupo 5 (interfaz web).

## Grupo 1 · Commit 1 — Crear tablas de categorías y etiquetas

Agrega las tablas categoria y etiqueta junto con sus campos, tipos de datos y registros iniciales.

**Archivos:**
- `TaskFlow/database/migrations/01_catalogos.sql`

## Grupo 1 · Commit 2 — Incorporar tabla de usuarios y datos iniciales

Crea la tabla usuario con identificación, nombres, apellidos, correo, tipo y número de documento, estado y datos de prueba.

**Archivos:**
- `TaskFlow/database/migrations/02_usuarios.sql`

## Grupo 1 · Commit 3 — Relacionar usuarios con proyectos

Crea proyecto y usuarioproyecto, agrega los proyectos de ejemplo y registra las asignaciones entre usuarios y proyectos.

**Archivos:**
- `TaskFlow/database/migrations/03_proyectos_usuarios.sql`

## Grupo 1 · Commit 4 — Agregar plantillas, tareas y asociaciones

Incorpora plantilla, tarea, etiquetausuario y usuariotarea con sus registros iniciales para completar el modelo funcional.

**Archivos:**
- `TaskFlow/database/migrations/04_plantillas_tareas_relaciones.sql`

## Grupo 1 · Commit 5 — Definir índices y restricciones de integridad

Agrega claves primarias, índices únicos, autoincrementos y claves foráneas para mantener la integridad entre las nueve tablas.

**Archivos:**
- `TaskFlow/database/migrations/05_indices_y_claves_foraneas.sql`
- `TaskFlow/database/TaskFlow.sql`
- `TaskFlow/database/README.md`

## Grupo 2 · Commit 1 — Preparar estructura Maven y configuración Spring Boot

Incluye el pom.xml con Spring Boot 3.5, Java 21, dependencias Web, Data JPA, MySQL y pruebas; agrega wrapper Maven, configuración de aplicación y archivos del proyecto Eclipse.

**Archivos:**
- `pom.xml`
- `mvnw`
- `mvnw.cmd`
- `.mvn/wrapper/maven-wrapper.properties`
- `.gitignore`
- `.gitattributes`
- `.classpath`
- `.project`
- `HELP.md`
- `src/main/resources/application.properties`
- `src/main/java/co/edu/ue/TaskFlowApplication.java`
- `src/main/java/META-INF/persistence.xml`
- `.settings/org.springframework.ide.eclipse.prefs`
- `.settings/org.eclipse.wst.common.component`
- `.settings/.jsdtscope`
- `.settings/org.eclipse.jdt.core.prefs`
- `.settings/org.eclipse.wst.common.project.facet.core.xml`
- `.settings/org.eclipse.jdt.apt.core.prefs`
- `.settings/org.eclipse.wst.jsdt.ui.superType.name`
- `.settings/org.eclipse.wst.common.project.facet.core.prefs.xml`
- `.settings/org.eclipse.core.resources.prefs`
- `.settings/org.eclipse.wst.jsdt.ui.superType.container`
- `.settings/org.eclipse.wst.validation.prefs`
- `.settings/org.eclipse.m2e.core.prefs`
- `.settings/org.eclipse.jpt.core.prefs`

## Grupo 2 · Commit 2 — Modelar la entidad Usuario y sus asociaciones

Agrega Usuario.java como entidad JPA de la tabla usuario, con sus atributos, identificador, getters, setters y relaciones con plantillas, proyectos y tareas.

**Archivos:**
- `src/main/java/co/edu/ue/entities/Usuario.java`

## Grupo 2 · Commit 3 — Mapear categorías y etiquetas como entidades JPA

Agrega Categoria.java y Etiqueta.java, representando los catálogos de la base de datos y sus relaciones con tareas y asignaciones de etiquetas.

**Archivos:**
- `src/main/java/co/edu/ue/entities/Categoria.java`
- `src/main/java/co/edu/ue/entities/Etiqueta.java`

## Grupo 2 · Commit 4 — Definir entidades de proyectos, plantillas y tareas

Incorpora Proyecto.java, Plantilla.java y Tarea.java con sus columnas, identificadores, fechas, prioridades, estados y asociaciones principales.

**Archivos:**
- `src/main/java/co/edu/ue/entities/Proyecto.java`
- `src/main/java/co/edu/ue/entities/Plantilla.java`
- `src/main/java/co/edu/ue/entities/Tarea.java`

## Grupo 2 · Commit 5 — Completar entidades puente de las relaciones

Agrega UsuarioProyecto.java, UsuarioTarea.java y EtiquetaUsuario.java para representar las relaciones entre usuarios, proyectos, tareas y etiquetas.

**Archivos:**
- `src/main/java/co/edu/ue/entities/UsuarioProyecto.java`
- `src/main/java/co/edu/ue/entities/UsuarioTarea.java`
- `src/main/java/co/edu/ue/entities/EtiquetaUsuario.java`

## Grupo 3 · Commit 1 — Crear interfaces Spring Data JPA

Agrega las nueve interfaces JpaRepository que permiten consultar y persistir usuarios, tareas, categorías, proyectos, plantillas, etiquetas y relaciones.

**Archivos:**
- `src/main/java/co/edu/ue/jpa/CategoriaJpa.java`
- `src/main/java/co/edu/ue/jpa/EtiquetaJpa.java`
- `src/main/java/co/edu/ue/jpa/EtiquetaUsuarioJpa.java`
- `src/main/java/co/edu/ue/jpa/PlantillaJpa.java`
- `src/main/java/co/edu/ue/jpa/ProyectoJpa.java`
- `src/main/java/co/edu/ue/jpa/TareaJpa.java`
- `src/main/java/co/edu/ue/jpa/UsuarioJpa.java`
- `src/main/java/co/edu/ue/jpa/UsuarioProyectoJpa.java`
- `src/main/java/co/edu/ue/jpa/UsuarioTareaJpa.java`

## Grupo 3 · Commit 2 — Definir contratos de operaciones por entidad

Incorpora las interfaces del paquete interfaces, que declaran las operaciones de consulta, creación, actualización y desactivación utilizadas por los repositorios y servicios.

**Archivos:**
- `src/main/java/co/edu/ue/interfaces/CategoriaI.java`
- `src/main/java/co/edu/ue/interfaces/EtiquetaI.java`
- `src/main/java/co/edu/ue/interfaces/EtiquetaUsuarioI.java`
- `src/main/java/co/edu/ue/interfaces/PlantillaI.java`
- `src/main/java/co/edu/ue/interfaces/ProyectoI.java`
- `src/main/java/co/edu/ue/interfaces/TareaI.java`
- `src/main/java/co/edu/ue/interfaces/UsuarioI.java`
- `src/main/java/co/edu/ue/interfaces/UsuarioProyectoI.java`
- `src/main/java/co/edu/ue/interfaces/UsuarioTareaI.java`

## Grupo 3 · Commit 3 — Implementar repositorios de catálogos y contenido

Agrega los repositorios de Categoria, Etiqueta, Plantilla, Proyecto y Tarea para conectar los contratos con las interfaces JPA correspondientes.

**Archivos:**
- `src/main/java/co/edu/ue/respository/CategoriaRepository.java`
- `src/main/java/co/edu/ue/respository/EtiquetaRepository.java`
- `src/main/java/co/edu/ue/respository/PlantillaRepository.java`
- `src/main/java/co/edu/ue/respository/ProyectoRepository.java`
- `src/main/java/co/edu/ue/respository/TareaRepository.java`

## Grupo 3 · Commit 4 — Implementar repositorios de usuarios y asociaciones

Agrega UsuarioRepository, UsuarioProyectoRepository, UsuarioTareaRepository y EtiquetaUsuarioRepository para manejar usuarios y tablas de relación.

**Archivos:**
- `src/main/java/co/edu/ue/respository/UsuarioRepository.java`
- `src/main/java/co/edu/ue/respository/UsuarioProyectoRepository.java`
- `src/main/java/co/edu/ue/respository/UsuarioTareaRepository.java`
- `src/main/java/co/edu/ue/respository/EtiquetaUsuarioRepository.java`

## Grupo 3 · Commit 5 — Construir servicios para las operaciones de TaskFlow

Incorpora las clases de servicio de las nueve entidades. Cada servicio centraliza las operaciones y delega el acceso a datos en su repositorio.

**Archivos:**
- `src/main/java/co/edu/ue/service/CategoriaService.java`
- `src/main/java/co/edu/ue/service/EtiquetaService.java`
- `src/main/java/co/edu/ue/service/EtiquetaUsuarioService.java`
- `src/main/java/co/edu/ue/service/PlantillaService.java`
- `src/main/java/co/edu/ue/service/ProyectoService.java`
- `src/main/java/co/edu/ue/service/TareaService.java`
- `src/main/java/co/edu/ue/service/UsuarioProyectoService.java`
- `src/main/java/co/edu/ue/service/UsuarioService.java`
- `src/main/java/co/edu/ue/service/UsuarioTareaService.java`

## Grupo 4 · Commit 1 — Publicar endpoints REST de categorías y etiquetas

Agrega CategoriaController y EtiquetaController con rutas HTTP para listar, crear, actualizar y desactivar registros de los catálogos.

**Archivos:**
- `src/main/java/co/edu/ue/controller/CategoriaController.java`
- `src/main/java/co/edu/ue/controller/EtiquetaController.java`

## Grupo 4 · Commit 2 — Crear endpoints de administración de usuarios

Incorpora UsuarioController para consultar usuarios, buscar por documento, registrar, actualizar y desactivar usuarios mediante solicitudes HTTP.

**Archivos:**
- `src/main/java/co/edu/ue/controller/UsuarioController.java`

## Grupo 4 · Commit 3 — Exponer operaciones REST de proyectos y plantillas

Agrega ProyectoController y PlantillaController para gestionar proyectos y plantillas desde la aplicación cliente.

**Archivos:**
- `src/main/java/co/edu/ue/controller/ProyectoController.java`
- `src/main/java/co/edu/ue/controller/PlantillaController.java`

## Grupo 4 · Commit 4 — Implementar API REST para la gestión de tareas

Incorpora TareaController con endpoints de consulta, creación, actualización y desactivación de tareas.

**Archivos:**
- `src/main/java/co/edu/ue/controller/TareaController.java`

## Grupo 4 · Commit 5 — Completar endpoints de relaciones entre usuarios y recursos

Agrega EtiquetaUsuarioController, UsuarioProyectoController y UsuarioTareaController para administrar asociaciones entre usuarios, etiquetas, proyectos y tareas.

**Archivos:**
- `src/main/java/co/edu/ue/controller/EtiquetaUsuarioController.java`
- `src/main/java/co/edu/ue/controller/UsuarioProyectoController.java`
- `src/main/java/co/edu/ue/controller/UsuarioTareaController.java`

## Grupo 5 · Commit 1 — Integrar acceso y lógica general del cliente web

Sube la pantalla de inicio de sesión y sus estilos, junto con app.js, que centraliza la comunicación con la API y las acciones de autenticación, tareas, proyectos, equipo, informes y configuración.

**Archivos:**
- `src/main/resources/static/login.html`
- `src/main/resources/static/login.css`
- `src/main/resources/static/app.js`

## Grupo 5 · Commit 2 — Construir panel principal de productividad

Agrega index.html e Index.css con el menú de navegación, tarjetas de indicadores, tareas importantes, proyectos activos e información del panel principal.

**Archivos:**
- `src/main/resources/static/index.html`
- `src/main/resources/static/Index.css`

## Grupo 5 · Commit 3 — Desarrollar pantallas de tareas y proyectos

Incorpora Tareas.html, Tareas.css, Proyectos.html y Proyectos.css con formularios, listados, filtros y estilos para administrar tareas y proyectos.

**Archivos:**
- `src/main/resources/static/Tareas.html`
- `src/main/resources/static/Tareas.css`
- `src/main/resources/static/Proyectos.html`
- `src/main/resources/static/Proyectos.css`

## Grupo 5 · Commit 4 — Agregar gestión de equipo y configuración de cuenta

Incluye Equipo.html y Equipo.css para administrar miembros, además de Configuracion.html y Configuracion.css para el perfil, preferencias y opciones de datos.

**Archivos:**
- `src/main/resources/static/Equipo.html`
- `src/main/resources/static/Equipo.css`
- `src/main/resources/static/Configuracion.html`
- `src/main/resources/static/Configuracion.css`

## Grupo 5 · Commit 5 — Completar informes, ayuda y cierre de sesión

Agrega las pantallas Informes, Ayuda y Cerrarsesion con sus hojas de estilo para presentar productividad, soporte y confirmación de salida.

**Archivos:**
- `src/main/resources/static/Informes.html`
- `src/main/resources/static/Informes.css`
- `src/main/resources/static/Ayuda.html`
- `src/main/resources/static/Ayuda.css`
- `src/main/resources/static/Cerrarsesion.html`
- `src/main/resources/static/Cerrarsesion.css`

## Cómo aplicar los paquetes

1. Descarga los ZIP en orden, del 01 al 25.
2. Descomprime cada ZIP sobre la carpeta raíz `TaskFlow`, manteniendo las rutas internas.
3. Después de cada ZIP, agrega los archivos y crea un commit con el título correspondiente.
4. No borres archivos de etapas anteriores.
5. Para la base de datos, puedes importar `TaskFlow.sql` completo o ejecutar las cinco migraciones en orden; no uses ambos métodos sobre la misma base.
6. No subas la carpeta `.git` ni `target`; el ZIP final ya las excluye.
