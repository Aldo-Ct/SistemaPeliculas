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
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(nullable=false, unique=true, length=100)
    private String nombre;
    @Column(length=100)
    private String nacionalidad;
    private Integer anyoNacimiento;

    @OneToMany(mappedBy="director", cascade=CascadeType.ALL,
            fetch=FetchType.LAZY, orphanRemoval=true)
    private List<Pelicula> peliculas = new ArrayList<>();

}