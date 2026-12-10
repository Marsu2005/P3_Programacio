package excepciones;

/**
 * Excepció que es llença quan s'intenta accedir a una màquina buida
 */
public class MaquinaVaciaException extends Exception {
    public MaquinaVaciaException(String msg) {
        super(msg);
    }
}
