package excepciones;

/**
 * Excepción que se lanza cuando se intenta añadir un código repetido a una lista
 */
public class CodigoRepetidoException extends Exception {
    public CodigoRepetidoException(String missatge) {
        super(missatge);
    }
}