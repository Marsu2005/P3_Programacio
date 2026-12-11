package excepciones;

/**
 * Excepción que se lanza cuando se intenta realizar una operación sobre un trabajo que no está en el estado correcto.
 */
public class EstadoTrabajoIncorrectoException extends Exception {
    public EstadoTrabajoIncorrectoException(String msg) {
        super(msg);
    }
}
