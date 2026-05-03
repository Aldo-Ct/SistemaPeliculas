package pe.edu.upeu.sistemapeliculas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.UUID;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DirectorResponseDTO {
    // Datos que la API devuelve al cliente despues de consultar o guardar un director.
    private UUID id;
    private String nombre;
    private String nacionalidad;
    private Integer anyoNacimiento;
}
