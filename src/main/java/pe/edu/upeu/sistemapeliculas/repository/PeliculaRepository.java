package pe.edu.upeu.sistemapeliculas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upeu.sistemapeliculas.entity.Pelicula;

import java.util.UUID;

public interface PeliculaRepository extends JpaRepository<Pelicula, UUID> {

    boolean existsByTitulo(String titulo);

}
