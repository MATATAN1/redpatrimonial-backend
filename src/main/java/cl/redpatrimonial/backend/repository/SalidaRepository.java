package cl.redpatrimonial.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cl.redpatrimonial.backend.model.Salida;

@Repository
public interface SalidaRepository extends JpaRepository<Salida, Long> {
}
