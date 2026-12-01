package cl.redpatrimonial.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cl.redpatrimonial.backend.model.Aviso;

@Repository
public interface AvisoRepository extends JpaRepository<Aviso, Long> {

    // el mas reciente primero
    List<Aviso> findAllByOrderByFechaDesc();
}
