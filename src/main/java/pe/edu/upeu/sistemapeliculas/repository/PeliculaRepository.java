package pe.edu.upeu.sistemapeliculas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upeu.sistemapeliculas.entity.Pelicula;

import java.util.UUID;

// Repositorio JPA para operaciones CRUD de Pelicula.
public interface PeliculaRepository extends JpaRepository<Pelicula, UUID> {

    // Permite verificar si ya existe una pelicula con el mismo titulo.
    boolean existsByTitulo(String titulo);

}
