package damas.modelo;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

// Tablero de 8x8 con casillas alternadas y la lista de piezas en juego.//
public class Tablero implements Serializable {
    private static final long serialVersionUID = 1L;

    public static final int TAMANO = 8;

    private final Casilla[][] casillas = new Casilla[TAMANO][TAMANO];
    private final List<Pieza> piezas = new ArrayList<>();

    private Tablero() {
        for (int f = 0; f < TAMANO; f++) {
            for (int c = 0; c < TAMANO; c++) {
                casillas[f][c] = new Casilla(f, c);
            }
        }
    }

    // Tablero con las 12 piezas por jugador en su posicion inicial//
    public static Tablero nuevo() {
        Tablero t = new Tablero();
        for (int f = 0; f < TAMANO; f++) {
            for (int c = 0; c < TAMANO; c++) {
                if (!t.casillas[f][c].esOscura()) {
                    continue;
                }
                if (f <= 2) {
                    t.colocar(new Peon(Equipo.NEGRAS, f, c));
                } else if (f >= 5) {
                    t.colocar(new Peon(Equipo.BLANCAS, f, c));
                }
            }
        }
        return t;
    }

    //Tablero sin piezas (util para probar situaciones concretas).//
    public static Tablero vacio() {
        return new Tablero();
    }

    public void colocar(Pieza pieza) {
        if (!estaDentro(pieza.getFila(), pieza.getColumna())) {
            throw new IllegalArgumentException("posicion fuera del tablero");
        }
        Casilla casilla = casillas[pieza.getFila()][pieza.getColumna()];
        if (!casilla.esOscura() || !casilla.estaVacia()) {
            throw new IllegalArgumentException("La casilla no es valida para colocar una pieza");
        }
        casilla.setPieza(pieza);
        piezas.add(pieza);
    }

    public boolean estaDentro(int fila, int columna) {
        return fila >= 0 && fila < TAMANO && columna >= 0 && columna < TAMANO;
    }

    public Casilla getCasilla(int fila, int columna) {
        return casillas[fila][columna];
    }

    public Pieza getPieza(int fila, int columna) {
        return estaDentro(fila, columna) ? casillas[fila][columna].getPieza() : null;
    }

    // Copia de la lista de piezas, segura para recorrer mientras se modifica el tablero//
    public List<Pieza> getPiezas() {
        return new ArrayList<>(piezas);
    }

    public List<Pieza> getPiezas(Equipo equipo) {
        List<Pieza> lista = new ArrayList<>();
        for (Pieza p : piezas) {
            if (p.getEquipo() == equipo) {
                lista.add(p);
            }
        }
        return lista;
    }

    public int contar(Equipo equipo) {
        return getPiezas(equipo).size();
    }

    void quitar(Pieza pieza) {
        casillas[pieza.getFila()][pieza.getColumna()].setPieza(null);
        piezas.remove(pieza);
    }

    void mover(Pieza pieza, int fila, int columna) {
        casillas[pieza.getFila()][pieza.getColumna()].setPieza(null);
        pieza.setPosicion(fila, columna);
        casillas[fila][columna].setPieza(pieza);
    }

    //Reemplaza un peon por una dama en la misma casilla y la devuelve//
    Dama coronar(Pieza peon) {
        Dama dama = new Dama(peon.getEquipo(), peon.getFila(), peon.getColumna());
        int indice = piezas.indexOf(peon);
        piezas.set(indice, dama);
        casillas[peon.getFila()][peon.getColumna()].setPieza(dama);
        return dama;
    }
}
