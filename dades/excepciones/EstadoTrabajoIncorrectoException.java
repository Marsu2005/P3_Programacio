package excepciones;

/**
 * Excepció que es llença quan s'intenta canviar l'estat d'un treball a un estat incorrecte
 */
public class EstadoTrabajoIncorrectoException extends Exception {
    public EstadoTrabajoIncorrectoException(String msg) {
        super(msg);
    }
}
