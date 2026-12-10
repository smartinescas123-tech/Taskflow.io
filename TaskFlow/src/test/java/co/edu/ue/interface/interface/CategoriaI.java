package co.edu.ue.interfaces;

import java.util.List;
import java.util.Optional;
import co.edu.ue.entities.Categoria;

public interface CategoriaI {
    List<Categoria> getListCategoria();
    List<Categoria> saveCategoria(Categoria categoria);
    Categoria updateCategoria(Categoria categoria);
    Optional<Categoria> getCategoriaById(int id);
    Categoria removeCategoria(int id);
}
