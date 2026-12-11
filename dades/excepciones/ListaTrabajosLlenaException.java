package excepciones;

/**
 * Excepción que se lanza cuando se intenta agregar un trabajo a una lista de trabajos que ya está llena.
 */
public class ListaTrabajosLlenaException extends Exception {
    public ListaTrabajosLlenaException(String msg) {
        super(msg);
    }
}
