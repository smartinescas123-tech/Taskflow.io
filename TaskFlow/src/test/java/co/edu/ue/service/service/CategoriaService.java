package co.edu.ue.service;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Qualifier;
import co.edu.ue.entities.Categoria;
import co.edu.ue.interfaces.CategoriaI;
@Service
public class CategoriaService implements CategoriaI {
    private final CategoriaI repository;
    public CategoriaService(@Qualifier("categoriaRepository") CategoriaI repository) { this.repository = repository; }
    @Override public List<Categoria> getListCategoria() { return repository.getListCategoria(); }
    @Override public List<Categoria> saveCategoria(Categoria categoria) { return repository.saveCategoria(categoria); }
    @Override public Categoria updateCategoria(Categoria categoria) {
        if (repository.getCategoriaById(categoria.getCatId()).isPresent()) return repository.updateCategoria(categoria);
        return null;
    }
    @Override public Optional<Categoria> getCategoriaById(int id) { return repository.getCategoriaById(id); }
    @Override public Categoria removeCategoria(int id) {
        if (repository.getCategoriaById(id).isPresent()) return repository.removeCategoria(id);
        return null;
    }
}
