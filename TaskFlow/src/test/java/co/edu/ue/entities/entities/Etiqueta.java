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
@Table(name = "etiqueta")
@NamedQuery(name = "Etiqueta.findAll", query = "SELECT e FROM Etiqueta e")
public class Etiqueta implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Eti_ID")
    private int etiId;

    @Column(name = "Eti_nombre")
    private String etiNombre;

    @Column(name = "Eti_activa")
    private boolean etiActiva;

    @JsonIgnore
    @OneToMany(mappedBy = "etiqueta")
    private List<EtiquetaUsuario> etiquetaUsuarios;

    public Etiqueta() {
    }

    public int getEtiId() {
        return this.etiId;
    }

    public void setEtiId(int etiId) {
        this.etiId = etiId;
    }

    public String getEtiNombre() {
        return this.etiNombre;
    }

    public void setEtiNombre(String etiNombre) {
        this.etiNombre = etiNombre;
    }

    public boolean isEtiActiva() {
        return this.etiActiva;
    }

    public void setEtiActiva(boolean etiActiva) {
        this.etiActiva = etiActiva;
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
        etiquetaUsuario.setEtiqueta(this);
        return etiquetaUsuario;
    }

    public EtiquetaUsuario removeEtiquetaUsuario(EtiquetaUsuario etiquetaUsuario) {
        if (this.etiquetaUsuarios != null) this.etiquetaUsuarios.remove(etiquetaUsuario);
        etiquetaUsuario.setEtiqueta(null);
        return etiquetaUsuario;
    }
}
