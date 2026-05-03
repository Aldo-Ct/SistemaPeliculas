package pe.edu.upeu.sistemapeliculas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upeu.sistemapeliculas.entity.Pelicula;
import pe.edu.upeu.sistemapeliculas.entity.PeliculaGenero;

import java.util.List;
import java.util.UUID;

// Repositorio para la tabla intermedia PeliculaGenero.
public interface PeliculaGeneroRepository extends JpaRepository<PeliculaGenero, UUID> {
    // Busca todas las relaciones de generos pertenecientes a una pelicula.
    List<PeliculaGenero> findByPelicula(Pelicula pelicula);
}
