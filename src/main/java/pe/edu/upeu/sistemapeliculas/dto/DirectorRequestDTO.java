package pe.edu.upeu.sistemapeliculas.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DirectorRequestDTO {

    // Dato obligatorio que llega desde el cliente.
    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100, message = "El nombre debe tener máximo 100 caracteres")
    private String nombre;

    // Campo opcional, pero limitado a 100 caracteres.
    @Size(max = 100, message = "La nacionalidad debe tener máximo 100 caracteres")
    private String nacionalidad;

    // Se valida un rango razonable para el anio de nacimiento.
    @Min(value = 1800, message = "El año de nacimiento debe ser mayor o igual a 1800")
    @Max(value = 2100, message = "El año de nacimiento debe ser menor o igual a 2100")
    private Integer anyoNacimiento;
}
