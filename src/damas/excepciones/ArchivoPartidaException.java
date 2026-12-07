package damas.excepciones;

// Se lanza cuando un archivo (partida guardada o historial) no existe, esta dañado o no se puede escribir//
public class ArchivoPartidaException extends Exception {
    private static final long serialVersionUID = 1L;

    public ArchivoPartidaException(String mensaje) {
        super(mensaje);
    }

    public ArchivoPartidaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
