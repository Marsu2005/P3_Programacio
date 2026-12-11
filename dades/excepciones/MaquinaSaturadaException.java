package excepciones;

/**
 * Excepción que se lanza cuando se intenta agregar una máquina a una lista de máquinas que ya está llena.
 */
public class MaquinaSaturadaException extends Exception {
    public MaquinaSaturadaException(String msg) {
        super(msg);
    }
}
