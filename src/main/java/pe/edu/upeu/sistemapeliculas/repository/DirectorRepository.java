package pe.edu.upeu.sistemapeliculas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upeu.sistemapeliculas.entity.Director;

import java.util.UUID;

public interface DirectorRepository extends JpaRepository<Director, UUID> {
    boolean existsByNombre(String nombre);
}