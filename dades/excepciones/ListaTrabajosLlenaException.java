package excepciones;

/**
 * Excepció que es llença quan s'intenta afegir un treball a una llista plena
 */
public class ListaTrabajosLlenaException extends Exception {
    public ListaTrabajosLlenaException(String msg) {
        super(msg);
    }
}
