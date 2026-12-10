package co.edu.ue.respository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;
import co.edu.ue.entities.Etiqueta;
import co.edu.ue.interfaces.EtiquetaI;
import co.edu.ue.jpa.EtiquetaJpa;
@Repository
public class EtiquetaRepository implements EtiquetaI {
    private final EtiquetaJpa jpa;
    public EtiquetaRepository(EtiquetaJpa jpa) { this.jpa = jpa; }
    @Override public List<Etiqueta> getListEtiqueta() { return jpa.findAll(); }
    @Override public List<Etiqueta> saveEtiqueta(Etiqueta etiqueta) {
        etiqueta.setEtiId(0);
        jpa.save(etiqueta); return getListEtiqueta();
    }
    @Override public Etiqueta updateEtiqueta(Etiqueta etiqueta) { return jpa.save(etiqueta); }
    @Override public Optional<Etiqueta> getEtiquetaById(int id) { return jpa.findById(id); }
    @Override public Etiqueta removeEtiqueta(int id) {
        Etiqueta etiqueta = jpa.findById(id).orElse(null);
        if (etiqueta != null) { jpa.darDebaja(id); etiqueta.setEtiActiva(false); }
        return etiqueta;
    }
}
