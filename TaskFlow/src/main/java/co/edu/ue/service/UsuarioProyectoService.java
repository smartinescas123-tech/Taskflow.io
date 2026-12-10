package co.edu.ue.service;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Qualifier;
import co.edu.ue.entities.UsuarioProyecto;
import co.edu.ue.interfaces.UsuarioProyectoI;
@Service
public class UsuarioProyectoService implements UsuarioProyectoI {
    private final UsuarioProyectoI repository;
    public UsuarioProyectoService(@Qualifier("usuarioProyectoRepository") UsuarioProyectoI repository) { this.repository = repository; }
    @Override public List<UsuarioProyecto> getListUsuarioProyecto() { return repository.getListUsuarioProyecto(); }
    @Override public List<UsuarioProyecto> saveUsuarioProyecto(UsuarioProyecto usuarioProyecto) { return repository.saveUsuarioProyecto(usuarioProyecto); }
    @Override public UsuarioProyecto updateUsuarioProyecto(UsuarioProyecto usuarioProyecto) {
        if (repository.getUsuarioProyectoById(usuarioProyecto.getUsuProId()).isPresent()) return repository.updateUsuarioProyecto(usuarioProyecto);
        return null;
    }
    @Override public Optional<UsuarioProyecto> getUsuarioProyectoById(int id) { return repository.getUsuarioProyectoById(id); }
    @Override public UsuarioProyecto removeUsuarioProyecto(int id) {
        if (repository.getUsuarioProyectoById(id).isPresent()) return repository.removeUsuarioProyecto(id);
        return null;
    }
}
