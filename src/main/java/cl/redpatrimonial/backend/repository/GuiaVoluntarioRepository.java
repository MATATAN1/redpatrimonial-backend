package cl.redpatrimonial.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cl.redpatrimonial.backend.model.GuiaVoluntario;

@Repository
public interface GuiaVoluntarioRepository extends JpaRepository<GuiaVoluntario, Long> {

    boolean existsByCodigo(String codigo);
}
