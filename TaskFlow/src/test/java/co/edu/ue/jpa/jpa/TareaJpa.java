package co.edu.ue.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import co.edu.ue.entities.Tarea;

public interface TareaJpa extends JpaRepository<Tarea, Integer> {
}
