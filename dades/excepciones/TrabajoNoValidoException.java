package excepciones;

/**
 * Excepción que se lanza cuando se intenta añadir un trabajo no válido a una lista
 */
public class TrabajoNoValidoException extends Exception {
    public TrabajoNoValidoException(String mensaje) {
        super(mensaje);
    }
}