package co.edu.ue.jpa;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;
import co.edu.ue.entities.Usuario;

public interface UsuarioJpa extends JpaRepository<Usuario, Integer> {
    Optional<Usuario> findByUsuNumDoc(String usuNumDoc);
    @Modifying
    @Transactional
    @Query("UPDATE Usuario u SET u.usuEstado = false WHERE u.usuId = :code")
    int darDebaja(@Param("code") int code);
}
