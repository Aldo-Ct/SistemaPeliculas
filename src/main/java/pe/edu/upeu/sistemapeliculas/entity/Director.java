package pe.edu.upeu.sistemapeliculas.entity;

import jakarta.persistence.Column;
import jakarta.persistence.*;
import lombok.*;
import java.util.*;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Director {
    // Identificador unico generado automaticamente en formato UUID.
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    // Nombre unico del director. No se permiten dos directores con el mismo nombre.
    @Column(nullable=false, unique=true, length=100)
    private String nombre;

    // Pais o nacionalidad del director.
    @Column(length=100)
    private String nacionalidad;

    // Anio de nacimiento del director.
    private Integer anyoNacimiento;

    // Relacion 1 a N: un director puede tener muchas peliculas.
    // orphanRemoval elimina peliculas hijas si se quitan de esta lista.
    @OneToMany(mappedBy="director", cascade=CascadeType.ALL,
            fetch=FetchType.LAZY, orphanRemoval=true)
    private List<Pelicula> peliculas = new ArrayList<>();

}
