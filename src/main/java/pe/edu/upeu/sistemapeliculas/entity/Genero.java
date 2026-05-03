package pe.edu.upeu.sistemapeliculas.entity;

import jakarta.persistence.Column;
import jakarta.persistence.*;
import lombok.*;
import java.util.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Genero {
    // Identificador unico generado automaticamente.
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    // Nombre unico del genero cinematografico.
    @Column(nullable=false, unique=true, length=50)
    private String nombre;

    // Descripcion breve del genero.
    @Column(length=300)
    private String descripcion;

    // Relacion 1 a N hacia la tabla intermedia PeliculaGenero.
    // Un genero puede estar asociado a muchas peliculas.
    @OneToMany(mappedBy="genero", cascade=CascadeType.ALL,
            fetch=FetchType.LAZY, orphanRemoval=true)
    private List<PeliculaGenero> peliculaGeneros = new ArrayList<>();
}
