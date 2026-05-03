package pe.edu.upeu.sistemapeliculas.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.*;
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PeliculaGenero {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="pelicula_id", nullable=false)
    private Pelicula pelicula;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="genero_id", nullable=false)
    private Genero genero;
}
