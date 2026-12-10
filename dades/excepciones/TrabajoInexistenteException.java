package excepciones;

/**
 * Excepció que es llença quan s'intenta accedir a un treball que no existeix
 */
public class TrabajoInexistenteException extends Exception {
    public TrabajoInexistenteException(String msg) {
        super(msg);
    }
}
