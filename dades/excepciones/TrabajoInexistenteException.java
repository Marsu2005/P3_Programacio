package excepciones;

/**
 * Excepción que se lanza cuando se intenta acceder a un trabajo que no existe en la lista de trabajos.
 */
public class TrabajoInexistenteException extends Exception {
    public TrabajoInexistenteException(String msg) {
        super(msg);
    }
}
