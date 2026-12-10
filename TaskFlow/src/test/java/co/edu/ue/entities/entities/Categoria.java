package co.edu.ue.entities;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "categoria")
@NamedQuery(name = "Categoria.findAll", query = "SELECT c FROM Categoria c")
public class Categoria implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Cat_ID")
    private int catId;

    @Column(name = "Cat_Nombre")
    private String catNombre;

    @Column(name = "Cat_Descripcion")
    private String catDescripcion;

    @Column(name = "Cat_Activa")
    private boolean catActiva;

    @Column(name = "Cat_Color")
    private String catColor;

    @Column(name = "Cat_Icono")
    private String catIcono;

    @Column(name = "Cat_FechaCreacion")
    private LocalDate catFechaCreacion;

    @JsonIgnore
    @OneToMany(mappedBy = "categoria")
    private List<Tarea> tareas;

    public Categoria() {
    }

    public int getCatId() {
        return this.catId;
    }

    public void setCatId(int catId) {
        this.catId = catId;
    }

    public String getCatNombre() {
        return this.catNombre;
    }

    public void setCatNombre(String catNombre) {
        this.catNombre = catNombre;
    }

    public String getCatDescripcion() {
        return this.catDescripcion;
    }

    public void setCatDescripcion(String catDescripcion) {
        this.catDescripcion = catDescripcion;
    }

    public boolean isCatActiva() {
        return this.catActiva;
    }

    public void setCatActiva(boolean catActiva) {
        this.catActiva = catActiva;
    }

    public String getCatColor() {
        return this.catColor;
    }

    public void setCatColor(String catColor) {
        this.catColor = catColor;
    }

    public String getCatIcono() {
        return this.catIcono;
    }

    public void setCatIcono(String catIcono) {
        this.catIcono = catIcono;
    }

    public LocalDate getCatFechaCreacion() {
        return this.catFechaCreacion;
    }

    public void setCatFechaCreacion(LocalDate catFechaCreacion) {
        this.catFechaCreacion = catFechaCreacion;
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
        tarea.setCategoria(this);
        return tarea;
    }

    public Tarea removeTarea(Tarea tarea) {
        if (this.tareas != null) this.tareas.remove(tarea);
        tarea.setCategoria(null);
        return tarea;
    }
}
