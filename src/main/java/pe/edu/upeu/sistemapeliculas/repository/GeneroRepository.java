package pe.edu.upeu.sistemapeliculas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upeu.sistemapeliculas.entity.Genero;

import java.util.UUID;

// Repositorio JPA para operaciones CRUD de Genero.
public interface GeneroRepository extends JpaRepository<Genero, UUID> {
    // Permite validar nombres duplicados antes de guardar.
    boolean existsByNombre(String nombre);
}
