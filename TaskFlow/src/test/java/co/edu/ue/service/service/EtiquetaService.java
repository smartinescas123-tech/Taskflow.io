package co.edu.ue.service;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Qualifier;
import co.edu.ue.entities.Etiqueta;
import co.edu.ue.interfaces.EtiquetaI;
@Service
public class EtiquetaService implements EtiquetaI {
    private final EtiquetaI repository;
    public EtiquetaService(@Qualifier("etiquetaRepository") EtiquetaI repository) { this.repository = repository; }
    @Override public List<Etiqueta> getListEtiqueta() { return repository.getListEtiqueta(); }
    @Override public List<Etiqueta> saveEtiqueta(Etiqueta etiqueta) { return repository.saveEtiqueta(etiqueta); }
    @Override public Etiqueta updateEtiqueta(Etiqueta etiqueta) {
        if (repository.getEtiquetaById(etiqueta.getEtiId()).isPresent()) return repository.updateEtiqueta(etiqueta);
        return null;
    }
    @Override public Optional<Etiqueta> getEtiquetaById(int id) { return repository.getEtiquetaById(id); }
    @Override public Etiqueta removeEtiqueta(int id) {
        if (repository.getEtiquetaById(id).isPresent()) return repository.removeEtiqueta(id);
        return null;
    }
}
