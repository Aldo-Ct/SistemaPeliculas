package pe.edu.upeu.sistemapeliculas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class GeneroResponseDTO {
    // Datos que la API devuelve al cliente para representar un genero.
    private UUID id;
    private String nombre;
    private String descripcion;
}
