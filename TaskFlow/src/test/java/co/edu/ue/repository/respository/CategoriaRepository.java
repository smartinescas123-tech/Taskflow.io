package co.edu.ue.respository;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Repository;
import co.edu.ue.entities.Categoria;
import co.edu.ue.interfaces.CategoriaI;
import co.edu.ue.jpa.CategoriaJpa;
@Repository
public class CategoriaRepository implements CategoriaI {
    private final CategoriaJpa jpa;
    public CategoriaRepository(CategoriaJpa jpa) { this.jpa = jpa; }
    @Override public List<Categoria> getListCategoria() { return jpa.findAll(); }
    @Override public List<Categoria> saveCategoria(Categoria categoria) {
        categoria.setCatId(0);
        jpa.save(categoria); return getListCategoria();
    }
    @Override public Categoria updateCategoria(Categoria categoria) { return jpa.save(categoria); }
    @Override public Optional<Categoria> getCategoriaById(int id) { return jpa.findById(id); }
    @Override public Categoria removeCategoria(int id) {
        Categoria categoria = jpa.findById(id).orElse(null);
        if (categoria != null) { jpa.darDebaja(id); categoria.setCatActiva(false); }
        return categoria;
    }
}
