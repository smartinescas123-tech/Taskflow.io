package co.edu.ue.respository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;
import co.edu.ue.entities.Proyecto;
import co.edu.ue.interfaces.ProyectoI;
import co.edu.ue.jpa.ProyectoJpa;
@Repository
public class ProyectoRepository implements ProyectoI {
    private final ProyectoJpa jpa;
    public ProyectoRepository(ProyectoJpa jpa) { this.jpa = jpa; }
    @Override public List<Proyecto> getListProyecto() { return jpa.findAll(); }
    @Override public List<Proyecto> saveProyecto(Proyecto proyecto) {
        jpa.save(proyecto); return getListProyecto();
    }
    @Override public Proyecto updateProyecto(Proyecto proyecto) { return jpa.save(proyecto); }
    @Override public Optional<Proyecto> getProyectoById(String id) { return jpa.findById(id); }
    @Override public Proyecto removeProyecto(String id) {
        Proyecto proyecto = jpa.findById(id).orElse(null);
        if (proyecto != null) { jpa.darDebaja(id); proyecto.setProArchivado(true); }
        return proyecto;
    }
}
