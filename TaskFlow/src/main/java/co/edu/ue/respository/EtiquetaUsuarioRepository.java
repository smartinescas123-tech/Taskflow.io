package co.edu.ue.respository;
import java.util.List;
import java.util.Optional;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Repository;
import jakarta.persistence.PersistenceException;
import co.edu.ue.entities.EtiquetaUsuario;
import co.edu.ue.interfaces.EtiquetaUsuarioI;
import co.edu.ue.jpa.EtiquetaUsuarioJpa;
@Repository
public class EtiquetaUsuarioRepository implements EtiquetaUsuarioI {
    private final EtiquetaUsuarioJpa jpa;
    public EtiquetaUsuarioRepository(EtiquetaUsuarioJpa jpa) { this.jpa = jpa; }
    @Override public List<EtiquetaUsuario> getListEtiquetaUsuario() { return jpa.findAll(); }
    @Override public List<EtiquetaUsuario> saveEtiquetaUsuario(EtiquetaUsuario etiquetaUsuario) {
        etiquetaUsuario.setEtiUsuProId(0);
        jpa.save(etiquetaUsuario); return getListEtiquetaUsuario();
    }
    @Override public EtiquetaUsuario updateEtiquetaUsuario(EtiquetaUsuario etiquetaUsuario) { return jpa.save(etiquetaUsuario); }
    @Override public Optional<EtiquetaUsuario> getEtiquetaUsuarioById(int id) { return jpa.findById(id); }
    @Override public EtiquetaUsuario removeEtiquetaUsuario(int id) {
        EtiquetaUsuario etiquetaUsuario = jpa.findById(id).orElse(null);
        if (etiquetaUsuario != null) {
            try { jpa.delete(etiquetaUsuario); }
            catch (DataAccessException | PersistenceException ex) { return null; }
        }
        return etiquetaUsuario;
    }
}
