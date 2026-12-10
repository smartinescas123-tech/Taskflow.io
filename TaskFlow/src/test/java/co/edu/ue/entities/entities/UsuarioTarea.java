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
@Table(name = "usuariotarea")
@NamedQuery(name = "UsuarioTarea.findAll", query = "SELECT u FROM UsuarioTarea u")
public class UsuarioTarea implements Serializable {
    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "TarUsu_ID")
    private int tarUsuId;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "Tar_ID")
    private Tarea tarea;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "Usu_ID")
    private Usuario usuario;

    public UsuarioTarea() {
    }

    public int getTarUsuId() {
        return this.tarUsuId;
    }

    public void setTarUsuId(int tarUsuId) {
        this.tarUsuId = tarUsuId;
    }

    public Tarea getTarea() {
        return this.tarea;
    }

    public void setTarea(Tarea tarea) {
        this.tarea = tarea;
    }

    public Usuario getUsuario() {
        return this.usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}
