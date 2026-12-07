package damas.modelo;

import java.util.ArrayList;
import java.util.List;

// Dama: se mueve y captura en diagonal, hacia adelante y hacia atras.//
public class Dama extends Pieza {
    private static final long serialVersionUID = 1L;

    public Dama(Equipo equipo, int fila, int columna) {
        super(equipo, fila, columna);
    }

    @Override
    public List<int[]> direcciones() {
        List<int[]> lista = new ArrayList<>();
        lista.add(new int[]{-1, -1});
        lista.add(new int[]{-1, 1});
        lista.add(new int[]{1, -1});
        lista.add(new int[]{1, 1});
        return lista;
    }

    @Override
    public boolean esDama() {
        return true;
    }

    @Override
    public String getSimbolo() {
        return "♛";
    }
}
