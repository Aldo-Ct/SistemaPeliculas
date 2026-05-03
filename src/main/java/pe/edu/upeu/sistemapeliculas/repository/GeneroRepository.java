package pe.edu.upeu.sistemapeliculas.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.upeu.sistemapeliculas.entity.Genero;

import java.util.UUID;
public interface GeneroRepository extends JpaRepository<Genero, UUID> {
    boolean existsByNombre(String nombre);
}