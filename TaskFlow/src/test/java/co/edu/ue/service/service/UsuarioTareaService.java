package co.edu.ue.service;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Qualifier;
import co.edu.ue.entities.UsuarioTarea;
import co.edu.ue.interfaces.UsuarioTareaI;
@Service
public class UsuarioTareaService implements UsuarioTareaI {
    private final UsuarioTareaI repository;
    public UsuarioTareaService(@Qualifier("usuarioTareaRepository") UsuarioTareaI repository) { this.repository = repository; }
    @Override public List<UsuarioTarea> getListUsuarioTarea() { return repository.getListUsuarioTarea(); }
    @Override public List<UsuarioTarea> saveUsuarioTarea(UsuarioTarea usuarioTarea) { return repository.saveUsuarioTarea(usuarioTarea); }
    @Override public UsuarioTarea updateUsuarioTarea(UsuarioTarea usuarioTarea) {
        if (repository.getUsuarioTareaById(usuarioTarea.getTarUsuId()).isPresent()) return repository.updateUsuarioTarea(usuarioTarea);
        return null;
    }
    @Override public Optional<UsuarioTarea> getUsuarioTareaById(int id) { return repository.getUsuarioTareaById(id); }
    @Override public UsuarioTarea removeUsuarioTarea(int id) {
        if (repository.getUsuarioTareaById(id).isPresent()) return repository.removeUsuarioTarea(id);
        return null;
    }
}
