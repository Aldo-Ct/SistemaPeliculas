package pe.edu.upeu.sistemapeliculas.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PeliculaRequestDTO {

    // Titulo obligatorio que no debe venir vacio.
    @NotBlank(message = "El título es obligatorio")
    @Size(max = 200, message = "El título debe tener máximo 200 caracteres")
    private String titulo;

    // Sinopsis opcional de la pelicula.
    @Size(max = 1000, message = "La sinopsis debe tener máximo 1000 caracteres")
    private String sinopsis;

    // Anio obligatorio de estreno.
    @NotNull(message = "El año de estreno es obligatorio")
    @Min(value = 1888, message = "El año de estreno debe ser mayor o igual a 1888")
    private Integer anyoEstreno;

    // Duracion obligatoria, como minimo 1 minuto.
    @NotNull(message = "La duración en minutos es obligatoria")
    @Min(value = 1, message = "La duración debe ser al menos 1 minuto")
    private Integer duracionMinutos;

    // Clasificacion de contenido de la pelicula.
    @Size(max = 10, message = "La clasificación debe tener máximo 10 caracteres")
    private String clasificacion;

    // ID del director existente que se asociara a la pelicula.
    @NotNull(message = "El directorId es obligatorio")
    private UUID directorId;
}
