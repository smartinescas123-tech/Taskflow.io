package co.edu.ue.respository;
import java.util.List;
import java.util.Optional;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Repository;
import jakarta.persistence.PersistenceException;
import co.edu.ue.entities.UsuarioProyecto;
import co.edu.ue.interfaces.UsuarioProyectoI;
import co.edu.ue.jpa.UsuarioProyectoJpa;
@Repository
public class UsuarioProyectoRepository implements UsuarioProyectoI {
    private final UsuarioProyectoJpa jpa;
    public UsuarioProyectoRepository(UsuarioProyectoJpa jpa) { this.jpa = jpa; }
    @Override public List<UsuarioProyecto> getListUsuarioProyecto() { return jpa.findAll(); }
    @Override public List<UsuarioProyecto> saveUsuarioProyecto(UsuarioProyecto usuarioProyecto) {
        usuarioProyecto.setUsuProId(0);
        jpa.save(usuarioProyecto); return getListUsuarioProyecto();
    }
    @Override public UsuarioProyecto updateUsuarioProyecto(UsuarioProyecto usuarioProyecto) { return jpa.save(usuarioProyecto); }
    @Override public Optional<UsuarioProyecto> getUsuarioProyectoById(int id) { return jpa.findById(id); }
    @Override public UsuarioProyecto removeUsuarioProyecto(int id) {
        UsuarioProyecto usuarioProyecto = jpa.findById(id).orElse(null);
        if (usuarioProyecto != null) {
            try { jpa.delete(usuarioProyecto); }
            catch (DataAccessException | PersistenceException ex) { return null; }
        }
        return usuarioProyecto;
    }
}
