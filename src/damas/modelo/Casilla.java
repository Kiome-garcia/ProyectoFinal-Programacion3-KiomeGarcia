package damas.modelo;

import java.io.Serializable;

// Una casilla del tablero  Puede contener una pieza o estar vacía.//
public class Casilla implements Serializable {
    private static final long serialVersionUID = 1L;

    private final int fila;
    private final int columna;
    private Pieza pieza;

    public Casilla(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
    }

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }

    // Las piezas solo se colocan en casillas oscuras (alternadas)//
    public boolean esOscura() {
        return (fila + columna) % 2 == 1;
    }

    public boolean estaVacia() {
        return pieza == null;
    }

    public Pieza getPieza() {
        return pieza;
    }

    void setPieza(Pieza pieza) {
        this.pieza = pieza;
    }
}
