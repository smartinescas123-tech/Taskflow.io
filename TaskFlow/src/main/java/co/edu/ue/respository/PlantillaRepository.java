package co.edu.ue.respository;
import java.util.List;
import java.util.Optional;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Repository;
import jakarta.persistence.PersistenceException;
import co.edu.ue.entities.Plantilla;
import co.edu.ue.interfaces.PlantillaI;
import co.edu.ue.jpa.PlantillaJpa;
@Repository
public class PlantillaRepository implements PlantillaI {
    private final PlantillaJpa jpa;
    public PlantillaRepository(PlantillaJpa jpa) { this.jpa = jpa; }
    @Override public List<Plantilla> getListPlantilla() { return jpa.findAll(); }
    @Override public List<Plantilla> savePlantilla(Plantilla plantilla) {
        plantilla.setPlanId(0);
        jpa.save(plantilla); return getListPlantilla();
    }
    @Override public Plantilla updatePlantilla(Plantilla plantilla) { return jpa.save(plantilla); }
    @Override public Optional<Plantilla> getPlantillaById(int id) { return jpa.findById(id); }
    @Override public Plantilla removePlantilla(int id) {
        Plantilla plantilla = jpa.findById(id).orElse(null);
        if (plantilla != null) {
            try { jpa.delete(plantilla); }
            catch (DataAccessException | PersistenceException ex) { return null; }
        }
        return plantilla;
    }
}
