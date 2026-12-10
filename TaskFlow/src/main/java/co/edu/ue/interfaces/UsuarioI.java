package co.edu.ue.interfaces;

import java.util.List;
import java.util.Optional;
import co.edu.ue.entities.Usuario;

public interface UsuarioI {
    List<Usuario> getListUsuario();
    List<Usuario> saveUsuario(Usuario usuario);
    Usuario updateUsuario(Usuario usuario);
    Optional<Usuario> getUsuarioById(int id);
    Usuario removeUsuario(int id);
    Optional<Usuario> getUsuarioByDocument(String document);
}
