package co.edu.ue.service;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Qualifier;
import co.edu.ue.entities.Plantilla;
import co.edu.ue.interfaces.PlantillaI;
@Service
public class PlantillaService implements PlantillaI {
    private final PlantillaI repository;
    public PlantillaService(@Qualifier("plantillaRepository") PlantillaI repository) { this.repository = repository; }
    @Override public List<Plantilla> getListPlantilla() { return repository.getListPlantilla(); }
    @Override public List<Plantilla> savePlantilla(Plantilla plantilla) { return repository.savePlantilla(plantilla); }
    @Override public Plantilla updatePlantilla(Plantilla plantilla) {
        if (repository.getPlantillaById(plantilla.getPlanId()).isPresent()) return repository.updatePlantilla(plantilla);
        return null;
    }
    @Override public Optional<Plantilla> getPlantillaById(int id) { return repository.getPlantillaById(id); }
    @Override public Plantilla removePlantilla(int id) {
        if (repository.getPlantillaById(id).isPresent()) return repository.removePlantilla(id);
        return null;
    }
}
