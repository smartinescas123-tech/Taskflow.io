/* =========================================================
   TASKFLOW - SPRING BOOT + MYSQL (PARTE 1 DE 6)
   ========================================================= */

const API_URL = (window.location.protocol === 'file:') ? 'http://localhost:8080' : '';

const API = {
    async get(endpoint) {
        const res = await fetch(`${API_URL}${endpoint}`);
        if (!res.ok) throw new Error(`Error GET ${endpoint}`);
        return await res.json();
    },
    async post(endpoint, data) {
        const res = await fetch(`${API_URL}${endpoint}`, {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(data)
        });
        if (!res.ok) throw new Error(`Error POST ${endpoint}`);
        return await res.json();
    },
    async put(endpoint, data = null) {
        const options = { method: 'PUT', headers: { 'Content-Type': 'application/json' } };
        if (data) options.body = JSON.stringify(data);
        const res = await fetch(`${API_URL}${endpoint}`, options);
        if (!res.ok) throw new Error(`Error PUT ${endpoint}`);
        return await res.json();
    }
};

const ActividadLog = {
    get: () => JSON.parse(localStorage.getItem('tf_actividad')) || [],
    add: (texto) => {
        const lista = ActividadLog.get();
        const hora = new Date().toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' });
        lista.unshift({ texto, fecha: `Hoy - ${hora}` });
        if (lista.length > 10) lista.pop();
        localStorage.setItem('tf_actividad', JSON.stringify(lista));
    }
};

async function asegurarDatosBaseMySQL() {
    let usuarios = await API.get('/usuarios');
    if (usuarios.length === 0) {
        usuarios = await API.post('/usuarios', {
            usuNombre: 'Admin',
            usuApellido: 'TaskFlow',
            usuCorreo: 'admin@taskflow.com',
            usuTipDoc: 'CC',
            usuNumDoc: '10000000',
            usuEstado: true
        });
    }

    let categorias = await API.get('/categorias');
    if (categorias.length === 0) {
        categorias = await API.post('/categorias', {
            catNombre: 'General',
            catDescripcion: 'Categoría general',
            catActiva: true,
            catColor: '#2563EB',
            catIcono: 'folder',
            catFechaCreacion: new Date().toISOString().split('T')[0]
        });
    }

    let plantillas = await API.get('/plantillas');
    if (plantillas.length === 0) {
        plantillas = await API.post('/plantillas', {
            usuario: { usuId: usuarios[0].usuId },
            planNombre: 'Estándar',
            planDescripcion: 'Plantilla base',
            planPrioridad: 'media',
            planFechaCreacion: new Date().toISOString().split('T')[0]
        });
    }

    return {
        usuId: usuarios[0].usuId,
        catId: categorias[0].catId,
        planId: plantillas[0].planId
    };
}
/* =========================================================
   TASKFLOW - SPRING BOOT + MYSQL (PARTE 2 DE 6)
   ========================================================= */

async function abrirModalTarea() {
    const modal = document.getElementById('modal-tarea');
    if (!modal) return;
    const selectProyecto = document.getElementById('tarea-proyecto');
    if (selectProyecto) {
        const proyectos = await API.get('/proyectos');
        selectProyecto.innerHTML = '<option value="General">General (Sin proyecto)</option>';
        proyectos.forEach(p => {
            if (!p.proArchivado) {
                selectProyecto.innerHTML += `<option value="${p.proNombre}">${p.proNombre}</option>`;
            }
        });
    }
    modal.style.display = 'flex';
}

function cerrarModalTarea() {
    const modal = document.getElementById('modal-tarea');
    if (modal) modal.style.display = 'none';
    document.getElementById('form-tarea')?.reset();
}

function abrirModalTareaConEstado(estado) {
    const inputEstado = document.getElementById('tarea-estado-inicial');
    if (inputEstado) inputEstado.value = estado;
    abrirModalTarea();
}

async function guardarNuevaTarea(e) {
    e.preventDefault();
    const titulo = document.getElementById('tarea-titulo').value.trim();
    const proyecto = document.getElementById('tarea-proyecto').value;
    const prioridad = document.getElementById('tarea-prioridad').value;
    const fecha = document.getElementById('tarea-fecha').value || null;
    const estadoInicial = document.getElementById('tarea-estado-inicial')?.value || 'pendiente';
    if (!titulo) return;

    try {
        const base = await asegurarDatosBaseMySQL();
        await API.post('/tareas', {
            tarTitulo: titulo,
            tarDescripcion: proyecto,
            tarPrioridad: prioridad,
            tarEstado: estadoInicial,
            tarFechaLimite: fecha,
            tarFechaCreacion: new Date().toISOString().split('T')[0],
            categoria: { catId: base.catId },
            plantilla: { planId: base.planId }
        });

        ActividadLog.add(`Se creó la tarea "${titulo}" en MySQL.`);
        cerrarModalTarea();
        await renderizarDashboard();
        await renderizarProyectos();
    } catch (err) {
        alert('Error al guardar la tarea en Spring Boot.');
        console.error(err);
    }
}

async function renderizarDashboard(filtroBusqueda = '') {
    if (!document.getElementById('kpi-pendientes')) return;

    try {
        const [tareas, proyectos] = await Promise.all([
            API.get('/tareas'),
            API.get('/proyectos')
        ]);
        const activos = proyectos.filter(p => !p.proArchivado);

        const pendientes = tareas.filter(t => t.tarEstado === 'pendiente').length;
        const enProgreso = tareas.filter(t => t.tarEstado === 'progreso' || t.tarEstado === 'revision').length;
        const completadas = tareas.filter(t => t.tarEstado === 'completada').length;

        const hoy = new Date();
        hoy.setHours(0, 0, 0, 0);
        const proximas = tareas.filter(t => {
            if (t.tarEstado === 'completada' || !t.tarFechaLimite) return false;
            const fechaTarea = new Date(t.tarFechaLimite + 'T00:00:00');
            return (fechaTarea - hoy) / (1000 * 60 * 60 * 24) <= 3;
        }).length;

        document.getElementById('kpi-pendientes').textContent = pendientes;
        document.getElementById('kpi-progreso').textContent = enProgreso;
        document.getElementById('kpi-completadas').textContent = completadas;
        document.getElementById('kpi-vencer').textContent = proximas;

        const contTareas = document.getElementById('lista-tareas-importantes');
        const filtradas = tareas.filter(t =>
            t.tarEstado !== 'completada' &&
            (t.tarTitulo.toLowerCase().includes(filtroBusqueda.toLowerCase()) ||
             (t.tarDescripcion || '').toLowerCase().includes(filtroBusqueda.toLowerCase()))
        );

        contTareas.innerHTML = filtradas.length === 0
            ? `<p class="texto-vacio">No hay tareas pendientes en la base de datos.</p>`
            : filtradas.map(t => {
                const badgeClase = t.tarPrioridad === 'alta' ? 'badge-alta' : (t.tarPrioridad === 'media' ? 'badge-media' : 'badge-baja');
                const badgeTexto = t.tarPrioridad === 'alta' ? 'Prioridad alta' : (t.tarPrioridad === 'media' ? 'Prioridad media' : 'Prioridad baja');
                return `
                    <div class="tarjeta-tarea">
                        <div>
                            <span class="badge ${badgeClase}">${badgeTexto}</span>
                            <h4>${t.tarTitulo}</h4>
                            <p class="texto-secundario">Proyecto: ${t.tarDescripcion || 'General'}</p>
                        </div>
                        <div class="tarea-derecha">
                            <span class="fecha-texto">Vence: ${t.tarFechaLimite || 'Sin fecha'}</span>
                            <button class="btn-completar" onclick="completarTareaRapido(${t.tarId})" title="Completar">✓</button>
                        </div>
                    </div>
                `;
            }).join('');

        const contProy = document.getElementById('lista-proyectos-activos');
        contProy.innerHTML = activos.length === 0
            ? `<p class="texto-vacio">Aún no hay proyectos en MySQL.</p>`
            : activos.map((p, index) => {
                const tProy = tareas.filter(t => t.tarDescripcion === p.proNombre);
                const comp = tProy.filter(t => t.tarEstado === 'completada').length;
                const pct = tProy.length > 0 ? Math.round((comp / tProy.length) * 100) : 0;
                const colores = ['#2563EB', '#7C3AED', '#22D3EE', '#00C878'];
                return `
                    <div class="item-progreso">
                        <div class="progreso-info"><span>${p.proNombre}</span><span>${pct}%</span></div>
                        <div class="barra-fondo"><div class="barra-relleno" style="width:${pct}%;background:${colores[index % colores.length]};"></div></div>
                    </div>
                `;
            }).join('');

        document.getElementById('info-vencimiento-texto').textContent =
            proximas > 0 ? `Tienes ${proximas} tarea(s) próximas a vencer.` : `No hay tareas urgentes por vencer.`;

        const infoProy = document.getElementById('info-proyecto-texto');
        if (activos.length > 0) {
            const ultimo = activos[activos.length - 1];
            const tUlt = tareas.filter(t => t.tarDescripcion === ultimo.proNombre);
            const pctUlt = tUlt.length > 0 ? Math.round((tUlt.filter(t => t.tarEstado === 'completada').length / tUlt.length) * 100) : 0;
            infoProy.textContent = `El proyecto "${ultimo.proNombre}" lleva un ${pctUlt}% de avance.`;
        } else {
            infoProy.textContent = `Crea tu primer proyecto para ver su resumen aquí.`;
        }

        const acts = ActividadLog.get();
        document.getElementById('lista-actividad').innerHTML = acts.length === 0
            ? `<p class="texto-vacio">Sin actividad reciente.</p>`
            : acts.slice(0, 5).map(a => `<div class="item-actividad"><p>${a.texto}</p><span>${a.fecha}</span></div>`).join('');
    } catch (err) {
        console.error('Error cargando dashboard:', err);
    }
}

async function completarTareaRapido(tarId) {
    const tareas = await API.get('/tareas');
    const tarea = tareas.find(t => t.tarId === tarId);
    if (!tarea) return;
    tarea.tarEstado = 'completada';
    await API.put('/tareas', tarea);
    ActividadLog.add(`Se completó "${tarea.tarTitulo}".`);
    await renderizarDashboard();
}
/* =========================================================
   TASKFLOW - SPRING BOOT + MYSQL (PARTE 3 DE 6)
   ========================================================= */

function abrirModalProyecto() {
    const m = document.getElementById('modal-proyecto');
    if (m) m.style.display = 'flex';
}

function cerrarModalProyecto() {
    const m = document.getElementById('modal-proyecto');
    if (m) m.style.display = 'none';
    document.getElementById('form-proyecto')?.reset();
}

async function guardarNuevoProyecto(e) {
    e.preventDefault();
    const nombre = document.getElementById('proyecto-nombre').value.trim();
    const descripcion = document.getElementById('proyecto-desc').value.trim();
    if (!nombre) return;

    try {
        await API.post('/proyectos', {
            proNombre: nombre,
            proFechacreacion: new Date().toISOString().split('T')[0],
            proArchivado: false,
            proDescripcion: descripcion || 'Sin descripción'
        });
        ActividadLog.add(`Se creó el proyecto "${nombre}".`);
        cerrarModalProyecto();
        await renderizarProyectos();
    } catch (err) {
        alert('Error: Puede que ya exista un proyecto con ese nombre.');
        console.error(err);
    }
}

async function eliminarProyecto(nombre) {
    if (!confirm(`¿Archivar/eliminar el proyecto "${nombre}"?`)) return;
    await API.put(`/proyectos-down?name=${encodeURIComponent(nombre)}`);
    ActividadLog.add(`Se eliminó el proyecto "${nombre}".`);
    await renderizarProyectos();
}

async function moverEstadoTarea(tarId, nuevoEstado) {
    const tareas = await API.get('/tareas');
    const tarea = tareas.find(t => t.tarId === tarId);
    if (!tarea) return;
    tarea.tarEstado = nuevoEstado;
    await API.put('/tareas', tarea);
    ActividadLog.add(`Tarea "${tarea.tarTitulo}" movida a ${nuevoEstado}.`);
    await renderizarProyectos();
}

async function renderizarProyectos() {
    const contCards = document.getElementById('grid-proyectos-cards');
    if (!contCards) return;

    const [proyectosRaw, tareas] = await Promise.all([
        API.get('/proyectos'),
        API.get('/tareas')
    ]);
    const proyectos = proyectosRaw.filter(p => !p.proArchivado);

    const filtroSelect = document.getElementById('filtro-proyecto');
    const busqueda = (document.getElementById('buscador-proyectos')?.value || '').toLowerCase();
    const proySel = filtroSelect ? filtroSelect.value : 'todos';

    if (filtroSelect) {
        filtroSelect.innerHTML = '<option value="todos">Todos los proyectos</option>';
        proyectos.forEach(p => {
            filtroSelect.innerHTML += `<option value="${p.proNombre}" ${p.proNombre === proySel ? 'selected' : ''}>${p.proNombre}</option>`;
        });
    }

    contCards.innerHTML = proyectos.length === 0
        ? `<p class="texto-vacio">No hay proyectos en MySQL. Haz clic en "+ Nuevo proyecto".</p>`
        : proyectos.map(p => {
            const tProy = tareas.filter(t => t.tarDescripcion === p.proNombre);
            const comp = tProy.filter(t => t.tarEstado === 'completada').length;
            const pct = tProy.length > 0 ? Math.round((comp / tProy.length) * 100) : 0;
            return `
                <div class="card-proyecto">
                    <div class="card-proyecto-top">
                        <h4>${p.proNombre}</h4>
                        <button class="btn-eliminar-proyecto" onclick="eliminarProyecto('${p.proNombre}')">✕</button>
                    </div>
                    <p>${p.proDescripcion || 'Sin descripción'}</p>
                    <div class="progreso-info"><span>Progreso</span><span>${pct}%</span></div>
                    <div class="barra-fondo"><div class="barra-relleno" style="width:${pct}%;"></div></div>
                </div>
            `;
        }).join('');

    const filtradas = tareas.filter(t =>
        (proySel === 'todos' || (t.tarDescripcion || 'General') === proySel) &&
        (t.tarTitulo.toLowerCase().includes(busqueda) || (t.tarDescripcion || '').toLowerCase().includes(busqueda))
    );

    const estados = ['pendiente', 'progreso', 'revision', 'completada'];
    estados.forEach((estado, idx) => {
        const col = document.getElementById(`col-${estado}`);
        const count = document.getElementById(`count-${estado}`);
        const lista = filtradas.filter(t => t.tarEstado === estado);
        count.textContent = lista.length;

        col.innerHTML = lista.length === 0
            ? `<p class="texto-vacio">Sin tareas aquí</p>`
            : lista.map(t => {
                const badgeClase = t.tarPrioridad === 'alta' ? 'badge-alta' : (t.tarPrioridad === 'media' ? 'badge-media' : 'badge-baja');
                const badgeTexto = t.tarPrioridad === 'alta' ? 'Alta' : (t.tarPrioridad === 'media' ? 'Media' : 'Baja');
                const btnIzq = idx > 0 ? `<button class="btn-mover" onclick="moverEstadoTarea(${t.tarId}, '${estados[idx - 1]}')">←</button>` : '';
                const btnDer = idx < estados.length - 1 ? `<button class="btn-mover" onclick="moverEstadoTarea(${t.tarId}, '${estados[idx + 1]}')">→</button>` : '';
                return `
                    <div class="card-kanban">
                        <div class="card-kanban-top">
                            <span class="badge ${badgeClase}">${badgeTexto}</span>
                            <span class="etiqueta-proyecto">${t.tarDescripcion || 'General'}</span>
                        </div>
                        <h4>${t.tarTitulo}</h4>
                        <div class="card-kanban-footer">
                            <span>${t.tarFechaLimite || 'Sin fecha'}</span>
                            <div class="controles-movimiento">${btnIzq}${btnDer}</div>
                        </div>
                    </div>
                `;
            }).join('');
    });
}
/* =========================================================
   TASKFLOW - SPRING BOOT + MYSQL (PARTE 4 DE 6)
   ========================================================= */

let filtroEstadoActual = 'todas';

async function abrirModalEditarTarea(tarId = null) {
    const modal = document.getElementById('modal-tarea-crud');
    if (!modal) return;

    const selectProy = document.getElementById('crud-proyecto');
    const selectAsig = document.getElementById('crud-asignado');

    const [proyectos, usuarios, usuariosTareas] = await Promise.all([
        API.get('/proyectos'),
        API.get('/usuarios'),
        API.get('/usuarios-tareas')
    ]);

    selectProy.innerHTML = '<option value="General">General (Sin proyecto)</option>';
    proyectos.filter(p => !p.proArchivado).forEach(p => {
        selectProy.innerHTML += `<option value="${p.proNombre}">${p.proNombre}</option>`;
    });

    selectAsig.innerHTML = '<option value="">Sin asignar</option>';
    usuarios.filter(u => u.usuEstado).forEach(u => {
        selectAsig.innerHTML += `<option value="${u.usuId}">${u.usuNombre} ${u.usuApellido}</option>`;
    });

    if (tarId) {
        const tareas = await API.get('/tareas');
        const t = tareas.find(item => item.tarId === tarId);
        if (!t) return;
        const asigActual = usuariosTareas.find(ut => ut.tarea && ut.tarea.tarId === tarId);

        document.getElementById('titulo-modal-crud').textContent = 'Editar tarea';
        document.getElementById('edit-tarea-id').value = t.tarId;
        document.getElementById('crud-titulo').value = t.tarTitulo;
        selectProy.value = t.tarDescripcion || 'General';
        selectAsig.value = asigActual ? asigActual.usuario.usuId : '';
        document.getElementById('crud-prioridad').value = t.tarPrioridad;
        document.getElementById('crud-estado').value = t.tarEstado;
        document.getElementById('crud-fecha').value = t.tarFechaLimite || '';
    } else {
        document.getElementById('titulo-modal-crud').textContent = 'Nueva tarea';
        document.getElementById('form-tarea-crud').reset();
        document.getElementById('edit-tarea-id').value = '';
    }
    modal.style.display = 'flex';
}

function cerrarModalCrud() {
    const m = document.getElementById('modal-tarea-crud');
    if (m) m.style.display = 'none';
}

async function guardarTareaCrud(e) {
    e.preventDefault();
    const idEdit = document.getElementById('edit-tarea-id').value;
    const titulo = document.getElementById('crud-titulo').value.trim();
    const proyecto = document.getElementById('crud-proyecto').value;
    const usuIdAsignado = document.getElementById('crud-asignado').value;
    const prioridad = document.getElementById('crud-prioridad').value;
    const estado = document.getElementById('crud-estado').value;
    const fecha = document.getElementById('crud-fecha').value || null;
    if (!titulo) return;

    try {
        const base = await asegurarDatosBaseMySQL();
        let tareaGuardadaId = idEdit;

        if (idEdit) {
            const tareas = await API.get('/tareas');
            const actual = tareas.find(t => t.tarId == idEdit);
            await API.put('/tareas', {
                ...actual,
                tarTitulo: titulo,
                tarDescripcion: proyecto,
                tarPrioridad: prioridad,
                tarEstado: estado,
                tarFechaLimite: fecha
            });
            ActividadLog.add(`Se editó la tarea "${titulo}".`);
        } else {
            const listaCreada = await API.post('/tareas', {
                tarTitulo: titulo,
                tarDescripcion: proyecto,
                tarPrioridad: prioridad,
                tarEstado: estado,
                tarFechaLimite: fecha,
                tarFechaCreacion: new Date().toISOString().split('T')[0],
                categoria: { catId: base.catId },
                plantilla: { planId: base.planId }
            });
            tareaGuardadaId = listaCreada[listaCreada.length - 1].tarId;
            ActividadLog.add(`Se creó la tarea "${titulo}".`);
        }

        if (usuIdAsignado && tareaGuardadaId) {
            const relaciones = await API.get('/usuarios-tareas');
            const yaAsignado = relaciones.find(ut => ut.tarea?.tarId == tareaGuardadaId && ut.usuario?.usuId == usuIdAsignado);
            if (!yaAsignado) {
                await API.post('/usuarios-tareas', {
                    tarea: { tarId: parseInt(tareaGuardadaId) },
                    usuario: { usuId: parseInt(usuIdAsignado) }
                });
            }
        }

        cerrarModalCrud();
        await renderizarMisTareas();
    } catch (err) {
        alert('Error al guardar la tarea.');
        console.error(err);
    }
}

async function cambiarEstadoDesdeTabla(tarId, nuevoEstado) {
    const tareas = await API.get('/tareas');
    const t = tareas.find(item => item.tarId === tarId);
    if (!t) return;
    t.tarEstado = nuevoEstado;
    await API.put('/tareas', t);
    await renderizarMisTareas();
}

async function eliminarTarea(tarId) {
    if (!confirm('¿Eliminar esta tarea de la base de datos?')) return;

    try {
        // 1. Verificar si la tarea tiene un usuario asignado en USUARIOTAREA y desvincularlo primero
        const relaciones = await API.get('/usuarios-tareas');
        const asignacionesDeEstaTarea = relaciones.filter(ut => ut.tarea && ut.tarea.tarId === tarId);

        for (const ut of asignacionesDeEstaTarea) {
            await API.put(`/usuarios-tareas-down?code=${ut.tarUsuId}`);
        }

        // 2. Ahora sí eliminar la tarea de MySQL
        await API.put(`/tareas-down?code=${tarId}`);
        
        ActividadLog.add('Se eliminó una tarea.');
        await renderizarMisTareas();
    } catch (err) {
        alert('No se pudo eliminar la tarea. Revisa la consola de Eclipse.');
        console.error(err);
    }
}

async function renderizarMisTareas() {
    const tbody = document.getElementById('cuerpo-tabla-tareas');
    if (!tbody) return;

    const [tareas, usuariosTareas] = await Promise.all([
        API.get('/tareas'),
        API.get('/usuarios-tareas')
    ]);

    const busqueda = (document.getElementById('buscador-tareas')?.value || '').toLowerCase();
    const filtroPrio = document.getElementById('filtro-prioridad-tareas')?.value || 'todas';

    const filtradas = tareas.filter(t =>
        (filtroEstadoActual === 'todas' || t.tarEstado === filtroEstadoActual) &&
        (filtroPrio === 'todas' || t.tarPrioridad === filtroPrio) &&
        (t.tarTitulo.toLowerCase().includes(busqueda) || (t.tarDescripcion || '').toLowerCase().includes(busqueda))
    );

    const msgVacio = document.getElementById('mensaje-sin-tareas');
    if (filtradas.length === 0) {
        tbody.innerHTML = '';
        if (msgVacio) msgVacio.style.display = 'block';
        return;
    }

    if (msgVacio) msgVacio.style.display = 'none';
    tbody.innerHTML = filtradas.map(t => {
        const badgeClase = t.tarPrioridad === 'alta' ? 'badge-alta' : (t.tarPrioridad === 'media' ? 'badge-media' : 'badge-baja');
        const badgeTexto = t.tarPrioridad === 'alta' ? 'Alta' : (t.tarPrioridad === 'media' ? 'Media' : 'Baja');
        const rel = usuariosTareas.find(ut => ut.tarea && ut.tarea.tarId === t.tarId);
        const nombreAsignado = rel ? `${rel.usuario.usuNombre} ${rel.usuario.usuApellido}` : 'Sin asignar';

        return `
            <tr>
                <td class="${t.tarEstado === 'completada' ? 'tarea-completada-texto' : ''}"><strong>${t.tarTitulo}</strong></td>
                <td><span class="etiqueta-proyecto">${t.tarDescripcion || 'General'}</span></td>
                <td>${nombreAsignado}</td>
                <td><span class="badge ${badgeClase}">${badgeTexto}</span></td>
                <td>${t.tarFechaLimite || 'Sin fecha'}</td>
                <td>
                    <select class="select-estado-tabla" onchange="cambiarEstadoDesdeTabla(${t.tarId}, this.value)">
                        <option value="pendiente" ${t.tarEstado === 'pendiente' ? 'selected' : ''}>Por hacer</option>
                        <option value="progreso" ${t.tarEstado === 'progreso' ? 'selected' : ''}>En proceso</option>
                        <option value="revision" ${t.tarEstado === 'revision' ? 'selected' : ''}>En revisión</option>
                        <option value="completada" ${t.tarEstado === 'completada' ? 'selected' : ''}>Completada</option>
                    </select>
                </td>
                <td>
                    <div class="acciones-fila">
                        <button class="btn-accion" onclick="abrirModalEditarTarea(${t.tarId})">Editar</button>
                        <button class="btn-accion btn-eliminar" onclick="eliminarTarea(${t.tarId})">Eliminar</button>
                    </div>
                </td>
            </tr>
        `;
    }).join('');
}
/* =========================================================
   TASKFLOW - SPRING BOOT + MYSQL (PARTE 5 DE 6)
   ========================================================= */

function abrirModalMiembro() {
    const m = document.getElementById('modal-miembro');
    if (m) m.style.display = 'flex';
}

function cerrarModalMiembro() {
    const m = document.getElementById('modal-miembro');
    if (m) m.style.display = 'none';
    document.getElementById('form-miembro')?.reset();
}

async function guardarNuevoMiembro(e) {
    e.preventDefault();
    const nombreCompleto = document.getElementById('miembro-nombre').value.trim();
    const numDoc = document.getElementById('miembro-rol').value.trim();
    const correo = document.getElementById('miembro-correo').value.trim();
    const tipDoc = document.getElementById('miembro-area').value;

    const partes = nombreCompleto.split(' ');
    const usuNombre = partes[0];
    const usuApellido = partes.slice(1).join(' ') || 'Usuario';

    try {
        await API.post('/usuarios', {
            usuNombre,
            usuApellido,
            usuCorreo: correo,
            usuTipDoc: tipDoc,
            usuNumDoc: numDoc,
            usuEstado: true
        });
        ActividadLog.add(`Se registró a ${nombreCompleto} en MySQL.`);
        cerrarModalMiembro();
        await renderizarEquipo();
    } catch (err) {
        alert('Error al guardar usuario (verifica que el correo o documento no estén repetidos).');
        console.error(err);
    }
}

async function eliminarMiembro(usuId, nombre) {
    if (!confirm(`¿Desactivar/eliminar a ${nombre}?`)) return;
    await API.put(`/usuarios-down?code=${usuId}`);
    await renderizarEquipo();
}

async function renderizarEquipo() {
    const grid = document.getElementById('grid-equipo');
    if (!grid) return;

    const [usuariosRaw, tareas, usuariosTareas] = await Promise.all([
        API.get('/usuarios'),
        API.get('/tareas'),
        API.get('/usuarios-tareas')
    ]);
    const equipo = usuariosRaw.filter(u => u.usuEstado);
    const busqueda = (document.getElementById('buscador-equipo')?.value || '').toLowerCase();

    const tareasAsignadasIds = new Set(usuariosTareas.map(ut => ut.tarea?.tarId));
    document.getElementById('total-miembros').textContent = equipo.length;
    document.getElementById('total-asignadas-equipo').textContent = tareasAsignadasIds.size;
    document.getElementById('total-sin-asignar').textContent = Math.max(0, tareas.length - tareasAsignadasIds.size);

    const filtrados = equipo.filter(u =>
        `${u.usuNombre} ${u.usuApellido}`.toLowerCase().includes(busqueda) ||
        (u.usuCorreo || '').toLowerCase().includes(busqueda)
    );

    if (filtrados.length === 0) {
        grid.innerHTML = `<div class="texto-vacio">No hay usuarios activos en MySQL. Haz clic en "+ Agregar integrante".</div>`;
        return;
    }

    grid.innerHTML = filtrados.map(u => {
        const iniciales = `${u.usuNombre[0] || ''}${u.usuApellido[0] || ''}`.toUpperCase();
        const rels = usuariosTareas.filter(ut => ut.usuario && ut.usuario.usuId === u.usuId);
        const comp = rels.filter(ut => ut.tarea && ut.tarea.tarEstado === 'completada').length;

        return `
            <div class="card-miembro">
                <div>
                    <div class="miembro-header">
                        <div class="avatar-iniciales">${iniciales}</div>
                        <div class="miembro-info">
                            <h3>${u.usuNombre} ${u.usuApellido}</h3>
                            <span class="miembro-rol">${u.usuTipDoc || 'Doc'}: ${u.usuNumDoc || 'N/A'}</span>
                        </div>
                        <button class="btn-eliminar-miembro" onclick="eliminarMiembro(${u.usuId}, '${u.usuNombre}')">✕</button>
                    </div>
                    <div class="miembro-detalles">
                        <p><strong>Correo:</strong> ${u.usuCorreo || 'Sin correo'}</p>
                        <p><strong>Estado:</strong> Activo en BD</p>
                    </div>
                </div>
                <div class="miembro-metricas">
                    <div class="metrica-item"><span>${rels.length}</span><small>Asignadas</small></div>
                    <div class="metrica-item"><span style="color:#00C878;">${comp}</span><small>Completadas</small></div>
                    <div class="metrica-item"><span style="color:#22D3EE;">${rels.length - comp}</span><small>Pendientes</small></div>
                </div>
            </div>
        `;
    }).join('');
}

async function renderizarInformes() {
    const contEstados = document.getElementById('grafico-estados');
    if (!contEstados) return;

    const [tareas, proyectosRaw, usuariosRaw, usuariosTareas] = await Promise.all([
        API.get('/tareas'),
        API.get('/proyectos'),
        API.get('/usuarios'),
        API.get('/usuarios-tareas')
    ]);
    const proyectos = proyectosRaw.filter(p => !p.proArchivado);
    const equipo = usuariosRaw.filter(u => u.usuEstado);

    const total = tareas.length;
    const comp = tareas.filter(t => t.tarEstado === 'completada').length;
    const tasa = total > 0 ? Math.round((comp / total) * 100) : 0;

    document.getElementById('inf-tasa-cumplimiento').textContent = `${tasa}%`;
    document.getElementById('inf-total-tareas').textContent = total;
    document.getElementById('inf-total-proyectos').textContent = proyectos.length;
    document.getElementById('inf-promedio-equipo').textContent = equipo.length > 0 ? (usuariosTareas.length / equipo.length).toFixed(1) : 0;

    const estados = [
        { k: 'pendiente', n: 'Por hacer', c: '#2563EB' },
        { k: 'progreso', n: 'En proceso', c: '#7C3AED' },
        { k: 'revision', n: 'En revisión', c: '#22D3EE' },
        { k: 'completada', n: 'Completadas', c: '#00C878' }
    ];
    contEstados.innerHTML = estados.map(e => {
        const cant = tareas.filter(t => t.tarEstado === e.k).length;
        const pct = total > 0 ? Math.round((cant / total) * 100) : 0;
        return `<div class="item-barra"><div class="barra-etiquetas"><span>${e.n} (${cant})</span><span>${pct}%</span></div><div class="barra-fondo"><div class="barra-relleno" style="width:${pct}%;background:${e.c};"></div></div></div>`;
    }).join('');

    const prios = [
        { k: 'alta', n: 'Prioridad Alta', c: '#EF4444' },
        { k: 'media', n: 'Prioridad Media', c: '#7C3AED' },
        { k: 'baja', n: 'Prioridad Baja', c: '#0284C7' }
    ];
    document.getElementById('grafico-prioridades').innerHTML = prios.map(p => {
        const cant = tareas.filter(t => t.tarPrioridad === p.k).length;
        const pct = total > 0 ? Math.round((cant / total) * 100) : 0;
        return `<div class="item-barra"><div class="barra-etiquetas"><span>${p.n} (${cant})</span><span>${pct}%</span></div><div class="barra-fondo"><div class="barra-relleno" style="width:${pct}%;background:${p.c};"></div></div></div>`;
    }).join('');

    document.getElementById('tabla-inf-proyectos').innerHTML = proyectos.length === 0
        ? `<tr><td colspan="4" class="texto-vacio">Sin proyectos.</td></tr>`
        : proyectos.map(p => {
            const tp = tareas.filter(t => t.tarDescripcion === p.proNombre);
            const cp = tp.filter(t => t.tarEstado === 'completada').length;
            const pct = tp.length > 0 ? Math.round((cp / tp.length) * 100) : 0;
            return `<tr><td><strong>${p.proNombre}</strong></td><td>${tp.length}</td><td>${cp}</td><td><span class="badge-porcentaje">${pct}%</span></td></tr>`;
        }).join('');

    document.getElementById('tabla-inf-equipo').innerHTML = equipo.length === 0
        ? `<tr><td colspan="4" class="texto-vacio">Sin integrantes.</td></tr>`
        : equipo.map(u => {
            const tm = usuariosTareas.filter(ut => ut.usuario && ut.usuario.usuId === u.usuId);
            const cm = tm.filter(ut => ut.tarea && ut.tarea.tarEstado === 'completada').length;
            return `<tr><td><strong>${u.usuNombre} ${u.usuApellido}</strong></td><td>${u.usuCorreo || ''}</td><td>${tm.length}</td><td style="color:#00C878;font-weight:bold;">${cm}</td></tr>`;
        }).join('');
}
/* =========================================================
   TASKFLOW - SPRING BOOT + MYSQL (PARTE 6 DE 6)
   ========================================================= */

async function exportarInformeCSV() {
    const tareas = await API.get('/tareas');
    if (tareas.length === 0) return alert('No hay tareas para exportar.');
    let csv = 'ID,Titulo,Proyecto,Prioridad,Estado,Fecha Limite\n';
    tareas.forEach(t => csv += `${t.tarId},"${t.tarTitulo}","${t.tarDescripcion || 'General'}","${t.tarPrioridad}","${t.tarEstado}","${t.tarFechaLimite || ''}"\n`);
    const a = document.createElement('a');
    a.href = URL.createObjectURL(new Blob([csv], { type: 'text/csv;charset=utf-8;' }));
    a.download = 'Reporte_TaskFlow_MySQL.csv';
    a.click();
}

async function exportarRespaldoJSON() {
    const [proyectos, tareas, usuarios] = await Promise.all([
        API.get('/proyectos'), API.get('/tareas'), API.get('/usuarios')
    ]);
    const a = document.createElement('a');
    a.href = URL.createObjectURL(new Blob([JSON.stringify({ proyectos, tareas, usuarios }, null, 2)], { type: 'application/json' }));
    a.download = 'Respaldo_TaskFlow_MySQL.json';
    a.click();
}

function limpiarSoloActividad() {
    if (confirm('¿Borrar historial reciente?')) {
        localStorage.removeItem('tf_actividad');
        alert('Historial limpiado.');
    }
}
async function reiniciarTodoElSistema() {
    if (!confirm('ADVERTENCIA: Se eliminarán TODAS las tareas y proyectos de la base de datos. ¿Deseas continuar?')) return;

    try {
        // 1. Eliminar primero la tabla más hija: ETIQUETAUSUARIO
        const etiquetasUsuarios = await API.get('/etiquetas-usuarios');
        for (const eu of etiquetasUsuarios) {
            await API.put(`/etiquetas-usuarios-down?code=${eu.etiUsuProId}`);
        }

        // 2. Eliminar relaciones intermedias: USUARIOTAREA y USUARIOPROYECTO
        const [usuariosTareas, usuariosProyectos] = await Promise.all([
            API.get('/usuarios-tareas'),
            API.get('/usuarios-proyectos')
        ]);

        for (const ut of usuariosTareas) {
            await API.put(`/usuarios-tareas-down?code=${ut.tarUsuId}`);
        }

        for (const up of usuariosProyectos) {
            await API.put(`/usuarios-proyectos-down?code=${up.usuProId}`);
        }

        // 3. Ahora sí eliminar todas las TAREAS y PROYECTOS
        const [tareas, proyectos] = await Promise.all([
            API.get('/tareas'),
            API.get('/proyectos')
        ]);

        for (const t of tareas) {
            await API.put(`/tareas-down?code=${t.tarId}`);
        }

        for (const p of proyectos) {
            if (!p.proArchivado) {
                await API.put(`/proyectos-down?name=${encodeURIComponent(p.proNombre)}`);
            }
        }

        // 4. Limpiar datos locales
        localStorage.clear();

        alert('Todos los datos han sido eliminados correctamente.');
        window.location.href = 'index.html';
    } catch (err) {
        alert('Error al eliminar datos. Revisa la consola de Eclipse.');
        console.error(err);
    }
}
/* =========================================================
   AUTENTICACIÓN Y SESIÓN DE USUARIO (login.html)
   ========================================================= */

function cambiarModoAuth(modo) {
    const formLogin = document.getElementById('form-login');
    const formReg = document.getElementById('form-registro');
    const tabLogin = document.getElementById('tab-login');
    const tabReg = document.getElementById('tab-registro');

    if (modo === 'login') {
        formLogin.style.display = 'block';
        formReg.style.display = 'none';
        tabLogin.classList.add('activo');
        tabReg.classList.remove('activo');
    } else {
        formLogin.style.display = 'none';
        formReg.style.display = 'block';
        tabLogin.classList.remove('activo');
        tabReg.classList.add('activo');
    }
}

document.addEventListener('DOMContentLoaded', () => {
    // 1. Iniciar sesión validando contra MySQL (/usuarios)
    const formLogin = document.getElementById('form-login');
    if (formLogin) {
        formLogin.addEventListener('submit', async (e) => {
            e.preventDefault();
            const correo = document.getElementById('login-correo').value.trim().toLowerCase();
            const doc = document.getElementById('login-documento').value.trim();
            const msgError = document.getElementById('error-login');

            try {
                const usuarios = await API.get('/usuarios');
                const encontrado = usuarios.find(u =>
                    u.usuEstado &&
                    (u.usuCorreo || '').toLowerCase() === correo &&
                    (u.usuNumDoc || '') === doc
                );

                if (encontrado) {
                    localStorage.setItem('tf_usuario_activo', JSON.stringify(encontrado));
                    window.location.href = 'index.html';
                } else {
                    msgError.textContent = 'Correo o número de documento incorrectos, o usuario inactivo.';
                    msgError.style.display = 'block';
                }
            } catch (err) {
                msgError.textContent = 'No se pudo conectar con el servidor Spring Boot.';
                msgError.style.display = 'block';
            }
        });
    }

    // 2. Registrar nuevo usuario en MySQL (POST /usuarios)
    const formReg = document.getElementById('form-registro');
    if (formReg) {
        formReg.addEventListener('submit', async (e) => {
            e.preventDefault();
            const usuNombre = document.getElementById('reg-nombre').value.trim();
            const usuApellido = document.getElementById('reg-apellido').value.trim();
            const usuTipDoc = document.getElementById('reg-tipdoc').value;
            const usuNumDoc = document.getElementById('reg-numdoc').value.trim();
            const usuCorreo = document.getElementById('reg-correo').value.trim();
            const msgError = document.getElementById('error-registro');

            try {
                const listaActualizada = await API.post('/usuarios', {
                    usuNombre,
                    usuApellido,
                    usuCorreo,
                    usuTipDoc,
                    usuNumDoc,
                    usuEstado: true
                });

                const nuevoUsuario = listaActualizada.find(u => u.usuCorreo === usuCorreo) || listaActualizada[listaActualizada.length - 1];
                localStorage.setItem('tf_usuario_activo', JSON.stringify(nuevoUsuario));
                window.location.href = 'index.html';
            } catch (err) {
                msgError.textContent = 'Error al registrar: verifica que el correo o documento no existan ya.';
                msgError.style.display = 'block';
            }
        });
    }

    // 3. Mostrar saludo personalizado si hay usuario logueado en index.html
    const usuarioActivo = JSON.parse(localStorage.getItem('tf_usuario_activo'));
    const subtituloMain = document.querySelector('.encabezado .texto-secundario');
    if (usuarioActivo && subtituloMain && document.getElementById('kpi-pendientes')) {
        subtituloMain.textContent = `Bienvenido a TaskFlow, ${usuarioActivo.usuNombre} ${usuarioActivo.usuApellido}. Aquí puedes consultar tu productividad.`;
    }
});

document.addEventListener('DOMContentLoaded', () => {
    document.getElementById('form-tarea')?.addEventListener('submit', guardarNuevaTarea);
    document.getElementById('form-proyecto')?.addEventListener('submit', guardarNuevoProyecto);
    document.getElementById('form-tarea-crud')?.addEventListener('submit', guardarTareaCrud);
    document.getElementById('form-miembro')?.addEventListener('submit', guardarNuevoMiembro);

    document.getElementById('buscador-main')?.addEventListener('input', e => renderizarDashboard(e.target.value));
    document.getElementById('buscador-proyectos')?.addEventListener('input', renderizarProyectos);
    document.getElementById('filtro-proyecto')?.addEventListener('change', renderizarProyectos);
    document.getElementById('buscador-tareas')?.addEventListener('input', renderizarMisTareas);
    document.getElementById('filtro-prioridad-tareas')?.addEventListener('change', renderizarMisTareas);
    document.getElementById('buscador-equipo')?.addEventListener('input', renderizarEquipo);

    const tabs = document.querySelectorAll('#filtros-estado .tab-btn');
    tabs.forEach(btn => {
        btn.addEventListener('click', () => {
            tabs.forEach(b => b.classList.remove('activo'));
            btn.classList.add('activo');
            filtroEstadoActual = btn.dataset.estado;
            renderizarMisTareas();
        });
    });

    const formPerfil = document.getElementById('form-perfil');
    if (formPerfil) {
        const perfil = JSON.parse(localStorage.getItem('tf_perfil')) || {};
        document.getElementById('cfg-nombre').value = perfil.nombre || '';
        document.getElementById('cfg-cargo').value = perfil.cargo || '';
        document.getElementById('cfg-correo').value = perfil.correo || '';
        formPerfil.addEventListener('submit', e => {
            e.preventDefault();
            localStorage.setItem('tf_perfil', JSON.stringify({
                nombre: document.getElementById('cfg-nombre').value,
                cargo: document.getElementById('cfg-cargo').value,
                correo: document.getElementById('cfg-correo').value
            }));
            const msg = document.getElementById('msg-perfil-guardado');
            if (msg) { msg.style.display = 'inline'; setTimeout(() => msg.style.display = 'none', 3000); }
        });
    }

    document.querySelectorAll('.faq-pregunta').forEach(btn => {
        btn.addEventListener('click', () => {
            const item = btn.parentElement;
            item.classList.toggle('abierto');
            btn.querySelector('.faq-icono').textContent = item.classList.contains('abierto') ? '−' : '+';
        });
    });

    document.getElementById('buscador-ayuda')?.addEventListener('input', e => {
        const txt = e.target.value.toLowerCase();
        let visibles = 0;
        document.querySelectorAll('.faq-item').forEach(item => {
            const match = item.textContent.toLowerCase().includes(txt);
            item.style.display = match ? 'block' : 'none';
            if (match) visibles++;
        });
        const msg = document.getElementById('sin-resultados-faq');
        if (msg) msg.style.display = visibles === 0 ? 'block' : 'none';
    });

    document.getElementById('form-soporte')?.addEventListener('submit', e => {
        e.preventDefault();
        e.target.reset();
        const alerta = document.getElementById('alerta-soporte');
        if (alerta) { alerta.style.display = 'block'; setTimeout(() => alerta.style.display = 'none', 4000); }
    });

    renderizarDashboard();
    renderizarProyectos();
    renderizarMisTareas();
    renderizarEquipo();
    renderizarInformes();
});
