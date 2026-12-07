package damas.excepciones;

//Se lanza cuando el jugador intenta un movimiento que rompe las reglas//
public class MovimientoInvalidoException extends Exception {
    private static final long serialVersionUID = 1L;

    public MovimientoInvalidoException(String mensaje) {
        super(mensaje);
    }
}
