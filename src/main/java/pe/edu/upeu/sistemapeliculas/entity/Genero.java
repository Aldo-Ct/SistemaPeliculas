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
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(nullable=false, unique=true, length=50)
    private String nombre;
    @Column(length=300)
    private String descripcion;

    @OneToMany(mappedBy="genero", cascade=CascadeType.ALL,
            fetch=FetchType.LAZY, orphanRemoval=true)
    private List<PeliculaGenero> peliculaGeneros = new ArrayList<>();
}
