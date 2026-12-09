package co.edu.ue.respository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;
import co.edu.ue.entities.Usuario;
import co.edu.ue.interfaces.UsuarioI;
import co.edu.ue.jpa.UsuarioJpa;
@Repository
public class UsuarioRepository implements UsuarioI {
    private final UsuarioJpa jpa;
    public UsuarioRepository(UsuarioJpa jpa) { this.jpa = jpa; }
    @Override public List<Usuario> getListUsuario() { return jpa.findAll(); }
    @Override public List<Usuario> saveUsuario(Usuario usuario) {
        usuario.setUsuId(0);
        jpa.save(usuario); return getListUsuario();
    }
    @Override public Usuario updateUsuario(Usuario usuario) { return jpa.save(usuario); }
    @Override public Optional<Usuario> getUsuarioById(int id) { return jpa.findById(id); }
    @Override public Usuario removeUsuario(int id) {
        Usuario usuario = jpa.findById(id).orElse(null);
        if (usuario != null) { jpa.darDebaja(id); usuario.setUsuEstado(false); }
        return usuario;
    }
    @Override public Optional<Usuario> getUsuarioByDocument(String document) { return jpa.findByUsuNumDoc(document); }
}
