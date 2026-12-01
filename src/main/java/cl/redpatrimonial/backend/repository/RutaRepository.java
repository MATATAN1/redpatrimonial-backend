package cl.redpatrimonial.backend.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cl.redpatrimonial.backend.model.Ruta;

@Repository
public interface RutaRepository extends JpaRepository<Ruta, Long> {

    boolean existsByParadasId(Long lugarId);
}
