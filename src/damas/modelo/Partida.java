package damas.modelo;

import damas.excepciones.MovimientoInvalidoException;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

// Lógica completa de una partida de damas//

public class Partida implements Serializable {
    private static final long serialVersionUID = 1L;

    private final Tablero tablero;
    private final Map<Equipo, Jugador> jugadores = new EnumMap<>(Equipo.class);
    private final List<Movimiento> historial = new ArrayList<>();
    private Equipo turno;
    private Pieza piezaEnCadena; // pieza que debe seguir capturando en el mismo turno
    private boolean terminada;
    private Equipo ganador;
    private int turnosJugados;

    public Partida(String nombreBlancas, String nombreNegras) {
        this(nombreBlancas, nombreNegras, Tablero.nuevo(), Equipo.BLANCAS);
    }

    // Constructor con tablero personalizado (para pruebas)//
    public Partida(String nombreBlancas, String nombreNegras, Tablero tablero, Equipo turnoInicial) {
        this.tablero = tablero;
        this.turno = turnoInicial;
        jugadores.put(Equipo.BLANCAS, new Jugador(limpiarNombre(nombreBlancas, "Jugador 1"), Equipo.BLANCAS));
        jugadores.put(Equipo.NEGRAS, new Jugador(limpiarNombre(nombreNegras, "Jugador 2"), Equipo.NEGRAS));
        verificarFin();
    }

    private static String limpiarNombre(String nombre, String porDefecto) {
        if (nombre == null || nombre.trim().isEmpty()) {
            return porDefecto;
        }
        return nombre.trim();
    }

    //consultas

    public Tablero getTablero() {
        return tablero;
    }

    public Equipo getTurno() {
        return turno;
    }

    public Jugador getJugador(Equipo equipo) {
        return jugadores.get(equipo);
    }

    public Jugador getJugadorActual() {
        return jugadores.get(turno);
    }

    public boolean isTerminada() {
        return terminada;
    }

    public Equipo getGanador() {
        return ganador;
    }

    public String getNombreGanador() {
        return ganador == null ? "" : jugadores.get(ganador).getNombre();
    }

    // Cantidad de turnos completados (una captura multiple cuenta como un solo turno)//
    public int getTurnosJugados() {
        return turnosJugados;
    }

    public List<Movimiento> getHistorial() {
        return Collections.unmodifiableList(historial);
    }

    public Pieza getPiezaEnCadena() {
        return piezaEnCadena;
    }

    // Movimientos validos de una pieza en este momento (aplicando la captura obligatoria).//
    public List<Movimiento> movimientosValidos(Pieza pieza) {
        List<Movimiento> vacia = new ArrayList<>();
        if (terminada || pieza == null || pieza.getEquipo() != turno) {
            return vacia;
        }
        if (piezaEnCadena != null && pieza != piezaEnCadena) {
            return vacia;
        }
        List<Movimiento> capturas = capturasDe(pieza);
        if (!capturas.isEmpty()) {
            return capturas;
        }
        if (piezaEnCadena != null || hayCapturaObligatoria()) {
            return vacia;
        }
        return simplesDe(pieza);
    }

    //True si el jugador en turno tiene alguna captura disponible entonces debe capturar//
    public boolean hayCapturaObligatoria() {
        if (piezaEnCadena != null) {
            return true;
        }
        for (Pieza p : tablero.getPiezas(turno)) {
            if (!capturasDe(p).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    private List<Movimiento> capturasDe(Pieza pieza) {
        List<Movimiento> lista = new ArrayList<>();
        int f = pieza.getFila();
        int c = pieza.getColumna();
        for (int[] d : pieza.direcciones()) {
            int mf = f + d[0];
            int mc = c + d[1];
            int lf = f + 2 * d[0];
            int lc = c + 2 * d[1];
            Pieza victima = tablero.getPieza(mf, mc);
            if (victima != null
                    && victima.getEquipo() != pieza.getEquipo()
                    && tablero.estaDentro(lf, lc)
                    && tablero.getPieza(lf, lc) == null) {
                lista.add(new Movimiento(f, c, lf, lc, mf, mc));
            }
        }
        return lista;
    }

    private List<Movimiento> simplesDe(Pieza pieza) {
        List<Movimiento> lista = new ArrayList<>();
        int f = pieza.getFila();
        int c = pieza.getColumna();
        for (int[] d : pieza.direcciones()) {
            int nf = f + d[0];
            int nc = c + d[1];
            if (tablero.estaDentro(nf, nc) && tablero.getPieza(nf, nc) == null) {
                lista.add(new Movimiento(f, c, nf, nc));
            }
        }
        return lista;
    }

    private boolean tieneMovimientos(Equipo equipo) {
        for (Pieza p : tablero.getPiezas(equipo)) {
            if (!movimientosValidos(p).isEmpty()) {
                return true;
            }
        }
        return false;
    }

    //acciones

    /**
     * Mueve una pieza si el movimiento es valido.
     *
     * @throws MovimientoInvalidoException si rompe alguna regla (la partida no cambia).
     */
    public void mover(int origenFila, int origenColumna, int destinoFila, int destinoColumna)
            throws MovimientoInvalidoException {
        if (terminada) {
            throw new MovimientoInvalidoException("La partida ya terminó.");
        }
        if (!tablero.estaDentro(origenFila, origenColumna) || !tablero.estaDentro(destinoFila, destinoColumna)) {
            throw new MovimientoInvalidoException("Esa casilla esta fuera del tablero.");
        }
        Pieza pieza = tablero.getPieza(origenFila, origenColumna);
        if (pieza == null) {
            throw new MovimientoInvalidoException("No hay ninguna pieza en esa casilla.");
        }
        if (pieza.getEquipo() != turno) {
            throw new MovimientoInvalidoException("Es el turno de " + getJugadorActual() + ".");
        }
        if (piezaEnCadena != null && pieza != piezaEnCadena) {
            throw new MovimientoInvalidoException("Debes seguir capturando con la misma pieza.");
        }

        Movimiento elegido = null;
        for (Movimiento m : movimientosValidos(pieza)) {
            if (m.getDestinoFila() == destinoFila && m.getDestinoColumna() == destinoColumna) {
                elegido = m;
                break;
            }
        }
        if (elegido == null) {
            if (hayCapturaObligatoria()) {
                throw new MovimientoInvalidoException("Captura obligatoria: debes capturar una pieza rival.");
            }
            throw new MovimientoInvalidoException(
                    "Movimiento no permitido: se avanza una casilla en diagonal (las damas también hacia atras).");
        }
        ejecutar(elegido, pieza);
    }

    private void ejecutar(Movimiento m, Pieza pieza) {
        historial.add(m);
        boolean capturo = m.esCaptura();
        if (capturo) {
            tablero.quitar(tablero.getPieza(m.getCapturaFila(), m.getCapturaColumna()));
            jugadores.get(turno).sumarCaptura();
        }
        tablero.mover(pieza, m.getDestinoFila(), m.getDestinoColumna());

        boolean corono = false;
        if (!pieza.esDama() && m.getDestinoFila() == turno.getFilaCoronacion()) {
            pieza = tablero.coronar(pieza);
            corono = true;
        }

        // Captura multiple: sigue el mismo turno si puede volver a capturar (salvo si acaba de coronar).
        if (capturo && !corono && !capturasDe(pieza).isEmpty()) {
            piezaEnCadena = pieza;
            return;
        }

        piezaEnCadena = null;
        turnosJugados++;
        turno = turno.oponente();
        verificarFin();
    }

    //Termina la partida si el jugador en turno no tiene piezas o no puede moverse//
    private void verificarFin() {
        if (tablero.contar(turno) == 0 || !tieneMovimientos(turno)) {
            terminada = true;
            ganador = turno.oponente();
        }
    }
}
