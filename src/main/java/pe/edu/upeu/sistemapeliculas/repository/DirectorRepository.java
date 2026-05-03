package pe.edu.upeu.sistemapeliculas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upeu.sistemapeliculas.entity.Director;

import java.util.UUID;

// Repositorio JPA para operaciones CRUD de Director.
public interface DirectorRepository extends JpaRepository<Director, UUID> {
    // Spring Data JPA genera esta consulta por el nombre del metodo.
    boolean existsByNombre(String nombre);
}
