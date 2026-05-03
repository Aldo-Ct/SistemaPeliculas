package pe.edu.upeu.sistemapeliculas.exception;

// Excepcion para indicar que un recurso solicitado no existe.
// El GlobalExceptionHandler la convierte en una respuesta HTTP 404.
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
