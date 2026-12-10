package co.edu.ue.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;
import co.edu.ue.entities.Etiqueta;

public interface EtiquetaJpa extends JpaRepository<Etiqueta, Integer> {
    @Modifying
    @Transactional
    @Query("UPDATE Etiqueta e SET e.etiActiva = false WHERE e.etiId = :code")
    int darDebaja(@Param("code") int code);
}
