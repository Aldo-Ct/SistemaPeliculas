package pe.edu.upeu.sistemapeliculas.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;
import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PeliculaConGenerosRequestDTO {

    // Datos principales de la pelicula.
    @NotBlank(message = "El título es obligatorio")
    @Size(max = 200, message = "El título debe tener máximo 200 caracteres")
    private String titulo;

    @Size(max = 1000, message = "La sinopsis debe tener máximo 1000 caracteres")
    private String sinopsis;

    @NotNull(message = "El año de estreno es obligatorio")
    @Min(value = 1888, message = "El año de estreno debe ser mayor o igual a 1888")
    private Integer anyoEstreno;

    @NotNull(message = "La duración en minutos es obligatoria")
    @Min(value = 1, message = "La duración debe ser al menos 1 minuto")
    private Integer duracionMinutos;

    @Size(max = 10, message = "La clasificación debe tener máximo 10 caracteres")
    private String clasificacion;

    @NotNull(message = "El directorId es obligatorio")
    private UUID directorId;

    // Lista de generos existentes que se asignaran a la pelicula.
    @NotEmpty(message = "Debe incluir al menos un género")
    private List<UUID> generoIds;
}
