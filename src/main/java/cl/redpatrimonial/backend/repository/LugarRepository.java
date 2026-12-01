package cl.redpatrimonial.backend.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import cl.redpatrimonial.backend.model.Lugar;

@Repository
public interface LugarRepository extends JpaRepository<Lugar, Long> {

    List<Lugar> findByNombreContainingIgnoreCaseOrComunaContainingIgnoreCase(String nombre, String comuna);
}
