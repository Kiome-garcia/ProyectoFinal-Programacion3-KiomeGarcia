package damas.modelo;

import java.util.ArrayList;
import java.util.List;

// peon: se mueve y captura en diagonal, solo hacia adelante//
public class Peon extends Pieza {
    private static final long serialVersionUID = 1L;

    public Peon(Equipo equipo, int fila, int columna) {
        super(equipo, fila, columna);
    }

    @Override
    public List<int[]> direcciones() {
        int d = getEquipo().getDireccion();
        List<int[]> lista = new ArrayList<>();
        lista.add(new int[]{d, -1});
        lista.add(new int[]{d, 1});
        return lista;
    }

    @Override
    public boolean esDama() {
        return false;
    }

    @Override
    public String getSimbolo() {
        return "o";
    }
}
