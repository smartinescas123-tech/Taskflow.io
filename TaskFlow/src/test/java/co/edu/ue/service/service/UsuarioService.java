package co.edu.ue.service;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Qualifier;
import co.edu.ue.entities.Usuario;
import co.edu.ue.interfaces.UsuarioI;
@Service
public class UsuarioService implements UsuarioI {
    private final UsuarioI repository;
    public UsuarioService(@Qualifier("usuarioRepository") UsuarioI repository) { this.repository = repository; }
    @Override public List<Usuario> getListUsuario() { return repository.getListUsuario(); }
    @Override public List<Usuario> saveUsuario(Usuario usuario) { return repository.saveUsuario(usuario); }
    @Override public Usuario updateUsuario(Usuario usuario) {
        if (repository.getUsuarioById(usuario.getUsuId()).isPresent()) return repository.updateUsuario(usuario);
        return null;
    }
    @Override public Optional<Usuario> getUsuarioById(int id) { return repository.getUsuarioById(id); }
    @Override public Usuario removeUsuario(int id) {
        if (repository.getUsuarioById(id).isPresent()) return repository.removeUsuario(id);
        return null;
    }
    @Override public Optional<Usuario> getUsuarioByDocument(String document) { return repository.getUsuarioByDocument(document); }
}
