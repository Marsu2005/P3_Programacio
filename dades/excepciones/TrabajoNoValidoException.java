package excepciones;

public class TrabajoNoValidoException extends Exception {
    public TrabajoNoValidoException(String mensaje) {
        super(mensaje);
    }
}