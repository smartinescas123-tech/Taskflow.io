package co.edu.ue.interfaces;

import java.util.List;
import java.util.Optional;
import co.edu.ue.entities.Etiqueta;

public interface EtiquetaI {
    List<Etiqueta> getListEtiqueta();
    List<Etiqueta> saveEtiqueta(Etiqueta etiqueta);
    Etiqueta updateEtiqueta(Etiqueta etiqueta);
    Optional<Etiqueta> getEtiquetaById(int id);
    Etiqueta removeEtiqueta(int id);
}
