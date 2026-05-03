package pe.edu.upeu.sistemapeliculas.entity;

import jakarta.persistence.*;
import lombok.*;
import java.util.*;
@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pelicula {
    // Identificador unico generado automaticamente.
    @Id @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    // Titulo unico de la pelicula.
    @Column(nullable=false, unique=true, length=200)
    private String titulo;

    // Resumen o descripcion de la pelicula.
    @Column(length=1000)
    private String sinopsis;

    // Anio en que se estreno la pelicula.
    @Column(nullable=false)
    private Integer anyoEstreno;

    // Duracion total de la pelicula en minutos.
    @Column(nullable=false)
    private Integer duracionMinutos;

    // Clasificacion de edad o contenido, por ejemplo G, PG-13 o R.
    @Column(length=10)
    private String clasificacion;

    // Relacion N a 1: muchas peliculas pueden pertenecer a un director.
    // El director es obligatorio, por eso nullable=false.
    @ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="director_id", nullable=false)
    private Director director;

    // Relacion 1 a N con la tabla intermedia que conecta peliculas y generos.
    @OneToMany(mappedBy="pelicula", cascade=CascadeType.ALL,
            fetch=FetchType.LAZY, orphanRemoval=true)
    private List<PeliculaGenero> peliculaGeneros = new ArrayList<>();
}
