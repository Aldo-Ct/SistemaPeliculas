package pe.edu.upeu.sistemapeliculas.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.*;
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PeliculaGenero {
    // Identificador unico de la relacion entre una pelicula y un genero.
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    // Pelicula asociada a esta relacion.
    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="pelicula_id", nullable=false)
    private Pelicula pelicula;

    // Genero asociado a esta relacion.
    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="genero_id", nullable=false)
    private Genero genero;
}
