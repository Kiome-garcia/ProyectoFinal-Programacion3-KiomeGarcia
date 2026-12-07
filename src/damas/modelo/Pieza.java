package damas.modelo;

import java.io.Serializable;
import java.util.List;

//
// Pieza abstracta del juego. Cada tipo de pieza decide en qué direcciones
// se puede mover (polimorfismo): el peon solo hacia adelante y la Dama hacia
// adelante y hacia atras.
//
public abstract class Pieza implements Serializable {
    private static final long serialVersionUID = 1L;

    private final Equipo equipo;
    private int fila;
    private int columna;

    protected Pieza(Equipo equipo, int fila, int columna) {
        this.equipo = equipo;
        this.fila = fila;
        this.columna = columna;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public int getFila() {
        return fila;
    }

    public int getColumna() {
        return columna;
    }

    void setPosicion(int fila, int columna) {
        this.fila = fila;
        this.columna = columna;
    }

    // Direcciones diagonales permitidas, como pares {deltaFila, deltaColumna}//
    public abstract List<int[]> direcciones();

    public abstract boolean esDama();

    public abstract String getSimbolo();
}
