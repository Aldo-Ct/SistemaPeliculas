package pe.edu.upeu.sistemapeliculas.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.*;
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pelicula {
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(nullable=false, unique=true, length=200)
    private String titulo;
    @Column(length=1000)
    private String sinopsis;
    @Column(nullable=false)
    private Integer anyoEstreno;
    @Column(nullable=false)
    private Integer duracionMinutos;
    @Column(length=10)
    private String clasificacion;

    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="director_id", nullable=false)
    private Director director;

    @OneToMany(mappedBy="pelicula", cascade=CascadeType.ALL,
            fetch=FetchType.LAZY, orphanRemoval=true)
    private List<PeliculaGenero> peliculaGeneros = new ArrayList<>();
}
