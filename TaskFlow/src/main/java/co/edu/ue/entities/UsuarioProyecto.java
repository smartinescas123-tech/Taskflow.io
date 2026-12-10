package co.edu.ue.entities;

import java.io.Serializable;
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
@Table(name = "usuarioproyecto")
@NamedQuery(name = "UsuarioProyecto.findAll", query = "SELECT u FROM UsuarioProyecto u")
public class UsuarioProyecto implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "UsuPro_ID")
    private int usuProId;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "Usu_ID")
    private Usuario usuario;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "Pro_nombre")
    private Proyecto proyecto;

    @JsonIgnore
    @OneToMany(mappedBy = "usuarioProyecto")
    private List<EtiquetaUsuario> etiquetaUsuarios;

    public UsuarioProyecto() {
    }

    public int getUsuProId() {
        return this.usuProId;
    }

    public void setUsuProId(int usuProId) {
        this.usuProId = usuProId;
    }

    public Usuario getUsuario() {
        return this.usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }

    public Proyecto getProyecto() {
        return this.proyecto;
    }

    public void setProyecto(Proyecto proyecto) {
        this.proyecto = proyecto;
    }

    public List<EtiquetaUsuario> getEtiquetaUsuarios() {
        return this.etiquetaUsuarios;
    }

    public void setEtiquetaUsuarios(List<EtiquetaUsuario> etiquetaUsuarios) {
        this.etiquetaUsuarios = etiquetaUsuarios;
    }

    public EtiquetaUsuario addEtiquetaUsuario(EtiquetaUsuario etiquetaUsuario) {
        if (this.etiquetaUsuarios == null) this.etiquetaUsuarios = new ArrayList<>();
        this.etiquetaUsuarios.add(etiquetaUsuario);
        etiquetaUsuario.setUsuarioProyecto(this);
        return etiquetaUsuario;
    }

    public EtiquetaUsuario removeEtiquetaUsuario(EtiquetaUsuario etiquetaUsuario) {
        if (this.etiquetaUsuarios != null) this.etiquetaUsuarios.remove(etiquetaUsuario);
        etiquetaUsuario.setUsuarioProyecto(null);
        return etiquetaUsuario;
    }
}
