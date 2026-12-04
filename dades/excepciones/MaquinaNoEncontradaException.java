package excepciones;

/**
 * Excepción que se lanza cuando se intenta acceder a una máquina que no existe en la lista
 */
public class MaquinaNoEncontradaException extends Exception {
    public MaquinaNoEncontradaException(String mensaje) {
        super(mensaje);
    }
}