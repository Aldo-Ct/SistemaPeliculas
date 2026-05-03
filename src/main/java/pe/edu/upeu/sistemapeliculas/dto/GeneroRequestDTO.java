package pe.edu.upeu.sistemapeliculas.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GeneroRequestDTO {

    // Nombre obligatorio del genero que se recibira en el JSON.
    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 50, message = "El nombre debe tener máximo 50 caracteres")
    private String nombre;

    // Descripcion opcional del genero.
    @Size(max = 300, message = "La descripción debe tener máximo 300 caracteres")
    private String descripcion;
}
