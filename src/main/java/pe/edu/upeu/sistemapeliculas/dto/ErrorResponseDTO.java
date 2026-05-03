package pe.edu.upeu.sistemapeliculas.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.Map;

@Data
@AllArgsConstructor
public class ErrorResponseDTO {
    // Fecha y hora en que ocurrio el error.
    private LocalDateTime timestamp;
    // Codigo HTTP numerico, por ejemplo 400 o 404.
    private int status;
    // Nombre del error HTTP.
    private String error;
    // Mensaje especifico para entender el problema.
    private String message;
    // Ruta del endpoint donde ocurrio el error.
    private String path;
    // Errores por campo cuando falla la validacion de un RequestDTO.
    private Map<String, String> validationErrors;
}
