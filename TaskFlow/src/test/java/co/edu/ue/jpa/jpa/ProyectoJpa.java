package co.edu.ue.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;
import co.edu.ue.entities.Proyecto;

public interface ProyectoJpa extends JpaRepository<Proyecto, String> {
    @Modifying
    @Transactional
    @Query("UPDATE Proyecto p SET p.proArchivado = true WHERE p.proNombre = :code")
    int darDebaja(@Param("code") String code);
}
