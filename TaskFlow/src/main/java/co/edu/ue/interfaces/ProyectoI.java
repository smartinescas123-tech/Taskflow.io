package co.edu.ue.interfaces;

import java.util.List;
import java.util.Optional;
import co.edu.ue.entities.Proyecto;

public interface ProyectoI {
    List<Proyecto> getListProyecto();
    List<Proyecto> saveProyecto(Proyecto proyecto);
    Proyecto updateProyecto(Proyecto proyecto);
    Optional<Proyecto> getProyectoById(String id);
    Proyecto removeProyecto(String id);
}
