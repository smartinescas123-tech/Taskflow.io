package co.edu.ue.entities;

import java.io.Serializable;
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
@Table(name = "usuario")
@NamedQuery(name = "Usuario.findAll", query = "SELECT u FROM Usuario u")
public class Usuario implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Usu_ID")
    private int usuId;

    @Column(name = "Usu_nombre")
    private String usuNombre;

    @Column(name = "Usu_apellido")
    private String usuApellido;

    @Column(name = "Usu_correo")
    private String usuCorreo;

    @Column(name = "Usu_tipDoc")
    private String usuTipDoc;

    @Column(name = "Usu_numDoc")
    private String usuNumDoc;

    @Column(name = "Usu_estado")
    private boolean usuEstado;

    @JsonIgnore
    @OneToMany(mappedBy = "usuario")
    private List<Plantilla> plantillas;

    @JsonIgnore
    @OneToMany(mappedBy = "usuario")
    private List<UsuarioProyecto> usuarioProyectos;

    @JsonIgnore
    @OneToMany(mappedBy = "usuario")
    private List<UsuarioTarea> usuarioTareas;

    public Usuario() {
    }

    public int getUsuId() {
        return this.usuId;
    }

    public void setUsuId(int usuId) {
        this.usuId = usuId;
    }

    public String getUsuNombre() {
        return this.usuNombre;
    }

    public void setUsuNombre(String usuNombre) {
        this.usuNombre = usuNombre;
    }

    public String getUsuApellido() {
        return this.usuApellido;
    }

    public void setUsuApellido(String usuApellido) {
        this.usuApellido = usuApellido;
    }

    public String getUsuCorreo() {
        return this.usuCorreo;
    }

    public void setUsuCorreo(String usuCorreo) {
        this.usuCorreo = usuCorreo;
    }

    public String getUsuTipDoc() {
        return this.usuTipDoc;
    }

    public void setUsuTipDoc(String usuTipDoc) {
        this.usuTipDoc = usuTipDoc;
    }

    public String getUsuNumDoc() {
        return this.usuNumDoc;
    }

    public void setUsuNumDoc(String usuNumDoc) {
        this.usuNumDoc = usuNumDoc;
    }

    public boolean isUsuEstado() {
        return this.usuEstado;
    }

    public void setUsuEstado(boolean usuEstado) {
        this.usuEstado = usuEstado;
    }

    public List<Plantilla> getPlantillas() {
        return this.plantillas;
    }

    public void setPlantillas(List<Plantilla> plantillas) {
        this.plantillas = plantillas;
    }

    public Plantilla addPlantilla(Plantilla plantilla) {
        if (this.plantillas == null) this.plantillas = new ArrayList<>();
        this.plantillas.add(plantilla);
        plantilla.setUsuario(this);
        return plantilla;
    }

    public Plantilla removePlantilla(Plantilla plantilla) {
        if (this.plantillas != null) this.plantillas.remove(plantilla);
        plantilla.setUsuario(null);
        return plantilla;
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
        usuarioProyecto.setUsuario(this);
        return usuarioProyecto;
    }

    public UsuarioProyecto removeUsuarioProyecto(UsuarioProyecto usuarioProyecto) {
        if (this.usuarioProyectos != null) this.usuarioProyectos.remove(usuarioProyecto);
        usuarioProyecto.setUsuario(null);
        return usuarioProyecto;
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
        usuarioTarea.setUsuario(this);
        return usuarioTarea;
    }

    public UsuarioTarea removeUsuarioTarea(UsuarioTarea usuarioTarea) {
        if (this.usuarioTareas != null) this.usuarioTareas.remove(usuarioTarea);
        usuarioTarea.setUsuario(null);
        return usuarioTarea;
    }
}
