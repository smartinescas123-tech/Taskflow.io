package co.edu.ue.interfaces;

import java.util.List;
import java.util.Optional;
import co.edu.ue.entities.UsuarioProyecto;

public interface UsuarioProyectoI {
    List<UsuarioProyecto> getListUsuarioProyecto();
    List<UsuarioProyecto> saveUsuarioProyecto(UsuarioProyecto usuarioProyecto);
    UsuarioProyecto updateUsuarioProyecto(UsuarioProyecto usuarioProyecto);
    Optional<UsuarioProyecto> getUsuarioProyectoById(int id);
    UsuarioProyecto removeUsuarioProyecto(int id);
}
