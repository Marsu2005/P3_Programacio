package excepciones;

/**
 * Excepció que es llença quan s'intenta afegir un treball a una màquina saturada
 */
public class MaquinaSaturadaException extends Exception {
    public MaquinaSaturadaException(String msg) {
        super(msg);
    }
}
