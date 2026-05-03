package pe.edu.upeu.sistemapeliculas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upeu.sistemapeliculas.entity.Pelicula;
import pe.edu.upeu.sistemapeliculas.entity.PeliculaGenero;

import java.util.List;
import java.util.UUID;

public interface PeliculaGeneroRepository extends JpaRepository<PeliculaGenero, UUID> {
    List<PeliculaGenero> findByPelicula(Pelicula pelicula);
}