package co.edu.ue.entities;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "plantilla")
@NamedQuery(name = "Plantilla.findAll", query = "SELECT p FROM Plantilla p")
public class Plantilla implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Plan_ID")
    private int planId;

    @Column(name = "Plan_nombre")
    private String planNombre;

    @Column(name = "Plan_descripcion")
    private String planDescripcion;

    @Column(name = "Plan_prioridad")
    private String planPrioridad;

    @Column(name = "Plan_fechaCreacion")
    private LocalDate planFechaCreacion;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "Usu_ID")
    private Usuario usuario;

    @JsonIgnore
    @OneToMany(mappedBy = "plantilla")
    private List<Tarea> tareas;

    public Plantilla() {
    }

    public int getPlanId() {
        return this.planId;
    }

    public void setPlanId(int planId) {
        this.planId = planId;
    }

    public String getPlanNombre() {
        return this.planNombre;
    }

    public void setPlanNombre(String planNombre) {
        this.planNombre = planNombre;
    }

    public String getPlanDescripcion() {
        return this.planDescripcion;
    }

    public void setPlanDescripcion(String planDescripcion) {
        this.planDescripcion = planDescripcion;
    }

    public String getPlanPrioridad() {
        return this.planPrioridad;
    }

    public void setPlanPrioridad(String planPrioridad) {
        this.planPrioridad = planPrioridad;
    }

    public LocalDate getPlanFechaCreacion() {
        return this.planFechaCreacion;
    }

    public void setPlanFechaCreacion(LocalDate planFechaCreacion) {
        this.planFechaCreacion = planFechaCreacion;
    }

    public Usuario getUsuario() {
        return this.usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public List<Tarea> getTareas() {
        return this.tareas;
    }

    public void setTareas(List<Tarea> tareas) {
        this.tareas = tareas;
    }

    public Tarea addTarea(Tarea tarea) {
        if (this.tareas == null) this.tareas = new ArrayList<>();
        this.tareas.add(tarea);
        tarea.setPlantilla(this);
        return tarea;
    }

    public Tarea removeTarea(Tarea tarea) {
        if (this.tareas != null) this.tareas.remove(tarea);
        tarea.setPlantilla(null);
        return tarea;
    }
}
