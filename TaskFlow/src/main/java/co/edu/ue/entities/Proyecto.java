package co.edu.ue.entities;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "proyecto")
@NamedQuery(name = "Proyecto.findAll", query = "SELECT p FROM Proyecto p")
public class Proyecto implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @Column(name = "Pro_nombre")
    private String proNombre;

    @Column(name = "Pro_fechacreacion")
    private LocalDate proFechacreacion;

    @Column(name = "Pro_archivado")
    private boolean proArchivado;

    @Column(name = "Pro_descripcion")
    private String proDescripcion;

    @JsonIgnore
    @OneToMany(mappedBy = "proyecto")
    private List<UsuarioProyecto> usuarioProyectos;

    public Proyecto() {
    }

    public String getProNombre() {
        return this.proNombre;
    }

    public void setProNombre(String proNombre) {
        this.proNombre = proNombre;
    }

    public LocalDate getProFechacreacion() {
        return this.proFechacreacion;
    }

    public void setProFechacreacion(LocalDate proFechacreacion) {
        this.proFechacreacion = proFechacreacion;
    }

    public boolean isProArchivado() {
        return this.proArchivado;
    }

    public void setProArchivado(boolean proArchivado) {
        this.proArchivado = proArchivado;
    }

    public String getProDescripcion() {
        return this.proDescripcion;
    }

    public void setProDescripcion(String proDescripcion) {
        this.proDescripcion = proDescripcion;
    }

    public List<UsuarioProyecto> getUsuarioProyectos() {
        return this.usuarioProyectos;
    }

    public void setUsuarioProyectos(List<UsuarioProyecto> usuarioProyectos) {
        this.usuarioProyectos = usuarioProyectos;
    }

    public UsuarioProyecto addUsuarioProyecto(UsuarioProyecto usuarioProyecto) {
        if (this.usuarioProyectos == null) this.usuarioProyectos = new ArrayList<>();
        this.usuarioProyectos.add(usuarioProyecto);
        usuarioProyecto.setProyecto(this);
        return usuarioProyecto;
    }

    public UsuarioProyecto removeUsuarioProyecto(UsuarioProyecto usuarioProyecto) {
        if (this.usuarioProyectos != null) this.usuarioProyectos.remove(usuarioProyecto);
        usuarioProyecto.setProyecto(null);
        return usuarioProyecto;
    }
}
