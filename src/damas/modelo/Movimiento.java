package damas.modelo;

import java.io.Serializable;

//
// Un paso de una pieza: un movimiento simple o un salto de captura.
// una captura multiple en un turno son varios Movimiento seguidos.
//
public class Movimiento implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int origenFila;
    private final int origenColumna;
    private final int destinoFila;
    private final int destinoColumna;
    private final int capturaFila;
    private final int capturaColumna;

    public Movimiento(int origenFila, int origenColumna, int destinoFila, int destinoColumna) {
        this(origenFila, origenColumna, destinoFila, destinoColumna, -1, -1);
    }

    public Movimiento(int origenFila, int origenColumna, int destinoFila, int destinoColumna,
                      int capturaFila, int capturaColumna) {
        this.origenFila = origenFila;
        this.origenColumna = origenColumna;
        this.destinoFila = destinoFila;
        this.destinoColumna = destinoColumna;
        this.capturaFila = capturaFila;
        this.capturaColumna = capturaColumna;
    }

    public int getOrigenFila() {
        return origenFila;
    }

    public int getOrigenColumna() {
        return origenColumna;
    }

    public int getDestinoFila() {
        return destinoFila;
    }

    public int getDestinoColumna() {
        return destinoColumna;
    }

    public int getCapturaFila() {
        return capturaFila;
    }

    public int getCapturaColumna() {
        return capturaColumna;
    }

    public boolean esCaptura() {
        return capturaFila >= 0;
    }

    @Override
    public String toString() {
        String s = "(" + origenFila + "," + origenColumna + ") -> (" + destinoFila + "," + destinoColumna + ")";
        return esCaptura() ? s + " captura (" + capturaFila + "," + capturaColumna + ")" : s;
    }
}
