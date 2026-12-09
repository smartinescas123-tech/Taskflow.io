package co.edu.ue.respository;
import java.util.List;
import java.util.Optional;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Repository;
import jakarta.persistence.PersistenceException;
import co.edu.ue.entities.Tarea;
import co.edu.ue.interfaces.TareaI;
import co.edu.ue.jpa.TareaJpa;
@Repository
public class TareaRepository implements TareaI {
    private final TareaJpa jpa;
    public TareaRepository(TareaJpa jpa) { this.jpa = jpa; }
    @Override public List<Tarea> getListTarea() { return jpa.findAll(); }
    @Override public List<Tarea> saveTarea(Tarea tarea) {
        tarea.setTarId(0);
        jpa.save(tarea); return getListTarea();
    }
    @Override public Tarea updateTarea(Tarea tarea) { return jpa.save(tarea); }
    @Override public Optional<Tarea> getTareaById(int id) { return jpa.findById(id); }
    @Override public Tarea removeTarea(int id) {
        Tarea tarea = jpa.findById(id).orElse(null);
        if (tarea != null) {
            try { jpa.delete(tarea); }
            catch (DataAccessException | PersistenceException ex) { return null; }
        }
        return tarea;
    }
}
