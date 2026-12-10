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
@Table(name = "tarea")
@NamedQuery(name = "Tarea.findAll", query = "SELECT t FROM Tarea t")
public class Tarea implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Tar_ID")
    private int tarId;

    @Column(name = "Tar_titulo")
    private String tarTitulo;

    @Column(name = "Tar_descripcion")
    private String tarDescripcion;

    @Column(name = "Tar_prioridad")
    private String tarPrioridad;

    @Column(name = "Tar_estado")
    private String tarEstado;

    @Column(name = "Tar_fechaLimite")
    private LocalDate tarFechaLimite;

    @Column(name = "Tar_fechaCreacion")
    private LocalDate tarFechaCreacion;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "Cat_ID")
    private Categoria categoria;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "Plan_ID")
    private Plantilla plantilla;

    @JsonIgnore
    @OneToMany(mappedBy = "tarea")
    private List<UsuarioTarea> usuarioTareas;

    public Tarea() {
    }

    public int getTarId() {
        return this.tarId;
    }

    public void setTarId(int tarId) {
        this.tarId = tarId;
    }

    public String getTarTitulo() {
        return this.tarTitulo;
    }

    public void setTarTitulo(String tarTitulo) {
        this.tarTitulo = tarTitulo;
    }

    public String getTarDescripcion() {
        return this.tarDescripcion;
    }

    public void setTarDescripcion(String tarDescripcion) {
        this.tarDescripcion = tarDescripcion;
    }

    public String getTarPrioridad() {
        return this.tarPrioridad;
    }

    public void setTarPrioridad(String tarPrioridad) {
        this.tarPrioridad = tarPrioridad;
    }

    public String getTarEstado() {
        return this.tarEstado;
    }

    public void setTarEstado(String tarEstado) {
        this.tarEstado = tarEstado;
    }

    public LocalDate getTarFechaLimite() {
        return this.tarFechaLimite;
    }

    public void setTarFechaLimite(LocalDate tarFechaLimite) {
        this.tarFechaLimite = tarFechaLimite;
    }

    public LocalDate getTarFechaCreacion() {
        return this.tarFechaCreacion;
    }

    public void setTarFechaCreacion(LocalDate tarFechaCreacion) {
        this.tarFechaCreacion = tarFechaCreacion;
    }

    public Categoria getCategoria() {
        return this.categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public Plantilla getPlantilla() {
        return this.plantilla;
    }

    public void setPlantilla(Plantilla plantilla) {
        this.plantilla = plantilla;
    }

    public List<UsuarioTarea> getUsuarioTareas() {
        return this.usuarioTareas;
    }

    public void setUsuarioTareas(List<UsuarioTarea> usuarioTareas) {
        this.usuarioTareas = usuarioTareas;
    }

    public UsuarioTarea addUsuarioTarea(UsuarioTarea usuarioTarea) {
        if (this.usuarioTareas == null) this.usuarioTareas = new ArrayList<>();
        this.usuarioTareas.add(usuarioTarea);
        usuarioTarea.setTarea(this);
        return usuarioTarea;
    }

    public UsuarioTarea removeUsuarioTarea(UsuarioTarea usuarioTarea) {
        if (this.usuarioTareas != null) this.usuarioTareas.remove(usuarioTarea);
        usuarioTarea.setTarea(null);
        return usuarioTarea;
    }
}
