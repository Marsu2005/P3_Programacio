package excepciones;

/**
 * Excepción que se lanza cuando se intenta añadir un elemento a una lista que ya está llena
 */
public class ListaLlenaException extends Exception {
    public ListaLlenaException(String missatge) {
        super(missatge);
    }
}