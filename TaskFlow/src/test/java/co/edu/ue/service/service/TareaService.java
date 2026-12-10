package co.edu.ue.service;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Qualifier;
import co.edu.ue.entities.Tarea;
import co.edu.ue.interfaces.TareaI;
@Service
public class TareaService implements TareaI {
    private final TareaI repository;
    public TareaService(@Qualifier("tareaRepository") TareaI repository) { this.repository = repository; }
    @Override public List<Tarea> getListTarea() { return repository.getListTarea(); }
    @Override public List<Tarea> saveTarea(Tarea tarea) { return repository.saveTarea(tarea); }
    @Override public Tarea updateTarea(Tarea tarea) {
        if (repository.getTareaById(tarea.getTarId()).isPresent()) return repository.updateTarea(tarea);
        return null;
    }
    @Override public Optional<Tarea> getTareaById(int id) { return repository.getTareaById(id); }
    @Override public Tarea removeTarea(int id) {
        if (repository.getTareaById(id).isPresent()) return repository.removeTarea(id);
        return null;
    }
}
