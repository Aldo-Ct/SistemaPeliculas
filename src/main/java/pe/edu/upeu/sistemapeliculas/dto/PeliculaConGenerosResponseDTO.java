package pe.edu.upeu.sistemapeliculas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PeliculaConGenerosResponseDTO {
    // Respuesta completa de pelicula con nombre del director y nombres de generos.
    private UUID id;
    private String titulo;
    private String sinopsis;
    private Integer anyoEstreno;
    private Integer duracionMinutos;
    private String clasificacion;
    private String directorNombre;
    private List<String> generoNombres;
}
