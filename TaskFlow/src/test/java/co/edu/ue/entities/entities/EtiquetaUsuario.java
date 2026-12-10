package co.edu.ue.entities;

import java.io.Serializable;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;

@Entity
@Table(name = "etiquetausuario")
@NamedQuery(name = "EtiquetaUsuario.findAll", query = "SELECT e FROM EtiquetaUsuario e")
public class EtiquetaUsuario implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "EtiUsuPro_ID")
    private int etiUsuProId;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "UsuPro_ID")
    private UsuarioProyecto usuarioProyecto;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "Eti_ID")
    private Etiqueta etiqueta;

    public EtiquetaUsuario() {
    }

    public int getEtiUsuProId() {
        return this.etiUsuProId;
    }

    public void setEtiUsuProId(int etiUsuProId) {
        this.etiUsuProId = etiUsuProId;
    }

    public UsuarioProyecto getUsuarioProyecto() {
        return this.usuarioProyecto;
    }

    public void setUsuarioProyecto(UsuarioProyecto usuarioProyecto) {
        this.usuarioProyecto = usuarioProyecto;
    }

    public Etiqueta getEtiqueta() {
        return this.etiqueta;
    }

    public void setEtiqueta(Etiqueta etiqueta) {
        this.etiqueta = etiqueta;
    }
}
