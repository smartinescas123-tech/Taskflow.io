package co.edu.ue.service;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Qualifier;
import co.edu.ue.entities.EtiquetaUsuario;
import co.edu.ue.interfaces.EtiquetaUsuarioI;
@Service
public class EtiquetaUsuarioService implements EtiquetaUsuarioI {
    private final EtiquetaUsuarioI repository;
    public EtiquetaUsuarioService(@Qualifier("etiquetaUsuarioRepository") EtiquetaUsuarioI repository) { this.repository = repository; }
    @Override public List<EtiquetaUsuario> getListEtiquetaUsuario() { return repository.getListEtiquetaUsuario(); }
    @Override public List<EtiquetaUsuario> saveEtiquetaUsuario(EtiquetaUsuario etiquetaUsuario) { return repository.saveEtiquetaUsuario(etiquetaUsuario); }
    @Override public EtiquetaUsuario updateEtiquetaUsuario(EtiquetaUsuario etiquetaUsuario) {
        if (repository.getEtiquetaUsuarioById(etiquetaUsuario.getEtiUsuProId()).isPresent()) return repository.updateEtiquetaUsuario(etiquetaUsuario);
        return null;
    }
    @Override public Optional<EtiquetaUsuario> getEtiquetaUsuarioById(int id) { return repository.getEtiquetaUsuarioById(id); }
    @Override public EtiquetaUsuario removeEtiquetaUsuario(int id) {
        if (repository.getEtiquetaUsuarioById(id).isPresent()) return repository.removeEtiquetaUsuario(id);
        return null;
    }
}
