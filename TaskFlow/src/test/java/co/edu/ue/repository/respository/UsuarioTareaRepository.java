package co.edu.ue.respository;
import java.util.List;
import java.util.Optional;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Repository;
import jakarta.persistence.PersistenceException;
import co.edu.ue.entities.UsuarioTarea;
import co.edu.ue.interfaces.UsuarioTareaI;
import co.edu.ue.jpa.UsuarioTareaJpa;
@Repository
public class UsuarioTareaRepository implements UsuarioTareaI {
    private final UsuarioTareaJpa jpa;
    public UsuarioTareaRepository(UsuarioTareaJpa jpa) { this.jpa = jpa; }
    @Override public List<UsuarioTarea> getListUsuarioTarea() { return jpa.findAll(); }
    @Override public List<UsuarioTarea> saveUsuarioTarea(UsuarioTarea usuarioTarea) {
        usuarioTarea.setTarUsuId(0);
        jpa.save(usuarioTarea); return getListUsuarioTarea();
    }
    @Override public UsuarioTarea updateUsuarioTarea(UsuarioTarea usuarioTarea) { return jpa.save(usuarioTarea); }
    @Override public Optional<UsuarioTarea> getUsuarioTareaById(int id) { return jpa.findById(id); }
    @Override public UsuarioTarea removeUsuarioTarea(int id) {
        UsuarioTarea usuarioTarea = jpa.findById(id).orElse(null);
        if (usuarioTarea != null) {
            try { jpa.delete(usuarioTarea); }
            catch (DataAccessException | PersistenceException ex) { return null; }
        }
        return usuarioTarea;
    }
}
