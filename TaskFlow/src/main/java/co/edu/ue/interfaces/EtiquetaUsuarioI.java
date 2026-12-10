package co.edu.ue.interfaces;

import java.util.List;
import java.util.Optional;
import co.edu.ue.entities.EtiquetaUsuario;

public interface EtiquetaUsuarioI {
    List<EtiquetaUsuario> getListEtiquetaUsuario();
    List<EtiquetaUsuario> saveEtiquetaUsuario(EtiquetaUsuario etiquetaUsuario);
    EtiquetaUsuario updateEtiquetaUsuario(EtiquetaUsuario etiquetaUsuario);
    Optional<EtiquetaUsuario> getEtiquetaUsuarioById(int id);
    EtiquetaUsuario removeEtiquetaUsuario(int id);
}
