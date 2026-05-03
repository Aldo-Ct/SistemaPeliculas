package pe.edu.upeu.sistemapeliculas.exception;

// Excepcion para indicar que se intenta crear o actualizar un recurso duplicado.
// El GlobalExceptionHandler la convierte en una respuesta HTTP 400.
public class DuplicateResourceException extends RuntimeException {
    public DuplicateResourceException(String message) {
        super(message);
    }
}
