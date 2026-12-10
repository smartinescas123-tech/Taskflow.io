package co.edu.ue.interfaces;

import java.util.List;
import java.util.Optional;
import co.edu.ue.entities.Tarea;

public interface TareaI {
    List<Tarea> getListTarea();
    List<Tarea> saveTarea(Tarea tarea);
    Tarea updateTarea(Tarea tarea);
    Optional<Tarea> getTareaById(int id);
    Tarea removeTarea(int id);
}
