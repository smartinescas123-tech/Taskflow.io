package co.edu.ue.service;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Qualifier;
import co.edu.ue.entities.Proyecto;
import co.edu.ue.interfaces.ProyectoI;
@Service
public class ProyectoService implements ProyectoI {
    private final ProyectoI repository;
    public ProyectoService(@Qualifier("proyectoRepository") ProyectoI repository) { this.repository = repository; }
    @Override public List<Proyecto> getListProyecto() { return repository.getListProyecto(); }
    @Override public List<Proyecto> saveProyecto(Proyecto proyecto) {
        if (proyecto.getProNombre() == null || proyecto.getProNombre().isBlank()) return null;
        if (repository.getProyectoById(proyecto.getProNombre()).isPresent()) return null;
        return repository.saveProyecto(proyecto);
    }
    @Override public Proyecto updateProyecto(Proyecto proyecto) {
        if (proyecto.getProNombre() != null && repository.getProyectoById(proyecto.getProNombre()).isPresent()) return repository.updateProyecto(proyecto);
        return null;
    }
    @Override public Optional<Proyecto> getProyectoById(String id) { return repository.getProyectoById(id); }
    @Override public Proyecto removeProyecto(String id) {
        if (repository.getProyectoById(id).isPresent()) return repository.removeProyecto(id);
        return null;
    }
}
