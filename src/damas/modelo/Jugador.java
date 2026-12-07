package damas.modelo;

import java.io.Serializable;

// Jugador con su nombre, su equipo y sus capturas//
public class Jugador implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String nombre;
    private final Equipo equipo;
    private int capturas;

    public Jugador(String nombre, Equipo equipo) {
        this.nombre = nombre;
        this.equipo = equipo;
    }

    public String getNombre() {
        return nombre;
    }

    public Equipo getEquipo() {
        return equipo;
    }

    public int getCapturas() {
        return capturas;
    }

    void sumarCaptura() {
        capturas++;
    }

    @Override
    public String toString() {
        return nombre + " (" + equipo.getNombre() + ")";
    }
}
