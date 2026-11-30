package excepciones;

public class MaquinaNoEncontradaException extends Exception {
    public MaquinaNoEncontradaException(String mensaje) {
        super(mensaje);
    }
}