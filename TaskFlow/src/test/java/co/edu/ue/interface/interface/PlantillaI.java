package co.edu.ue.interfaces;

import java.util.List;
import java.util.Optional;
import co.edu.ue.entities.Plantilla;

public interface PlantillaI {
    List<Plantilla> getListPlantilla();
    List<Plantilla> savePlantilla(Plantilla plantilla);
    Plantilla updatePlantilla(Plantilla plantilla);
    Optional<Plantilla> getPlantillaById(int id);
    Plantilla removePlantilla(int id);
}
