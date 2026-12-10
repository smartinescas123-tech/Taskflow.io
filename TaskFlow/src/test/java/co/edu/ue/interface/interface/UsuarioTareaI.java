package co.edu.ue.interfaces;

import java.util.List;
import java.util.Optional;
import co.edu.ue.entities.UsuarioTarea;

public interface UsuarioTareaI {
    List<UsuarioTarea> getListUsuarioTarea();
    List<UsuarioTarea> saveUsuarioTarea(UsuarioTarea usuarioTarea);
    UsuarioTarea updateUsuarioTarea(UsuarioTarea usuarioTarea);
    Optional<UsuarioTarea> getUsuarioTareaById(int id);
    UsuarioTarea removeUsuarioTarea(int id);
}
