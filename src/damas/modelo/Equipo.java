package damas.modelo;

//
// Equipo de un jugador.
// Las blancas empiezan abajo y avanzan hacia arriba (fila 0).
// Las negras empiezan arriba y avanzan hacia abajo (fila 7).
 //
public enum Equipo {
    BLANCAS("Blancas", -1, 0),
    NEGRAS("Negras", 1, 7);

    private final String nombre;
    private final int direccion;
    private final int filaCoronacion;

    Equipo(String nombre, int direccion, int filaCoronacion) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.filaCoronacion = filaCoronacion;
    }

    public String getNombre() {
        return nombre;
    }

    // -1 si el equipo avanza hacia filas menores, +1 si avanza hacia filas mayores//
    public int getDireccion() {
        return direccion;
    }

    // Fila donde un peon de este equipo se corona//
    public int getFilaCoronacion() {
        return filaCoronacion;
    }

    public Equipo oponente() {
        return this == BLANCAS ? NEGRAS : BLANCAS;
    }
}
