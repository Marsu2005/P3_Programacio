package excepciones;

/**
 * Excepció que es llença quan s'intenta afegir un treball no vàlid a una llista
 */
public class TrabajoNoValidoException extends Exception {
    public TrabajoNoValidoException(String mensaje) {
        super(mensaje);
    }
}