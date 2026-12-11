package excepciones;

/**
 * Excepción que se lanza cuando se intenta realizar una operación en una máquina que no tiene trabajos asignados.
 */
public class MaquinaVaciaException extends Exception {
    public MaquinaVaciaException(String msg) {
        super(msg);
    }
}
