package damas.persistencia;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

// Una fila del historial: fecha, ganador y cantidad de movimientos//
public final class RegistroPartida {
    private static final DateTimeFormatter FORMATO = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    private final String fecha;
    private final String ganador;
    private final int movimientos;

    public RegistroPartida(String fecha, String ganador, int movimientos) {
        this.fecha = limpiar(fecha);
        this.ganador = limpiar(ganador);
        this.movimientos = movimientos;
    }

    // Crea un registro con la fecha y hora actuales. //
    public static RegistroPartida nuevo(String ganador, int movimientos) {
        return new RegistroPartida(LocalDateTime.now().format(FORMATO), ganador, movimientos);
    }

    // Convierte una linea CSV en registro. Devuelve null si la linea esta dañada. //
    public static RegistroPartida desdeCsv(String linea) {
        if (linea == null) {
            return null;
        }
        String[] partes = linea.split(",", -1);
        if (partes.length != 3) {
            return null;
        }
        try {
            int mov = Integer.parseInt(partes[2].trim());
            return new RegistroPartida(partes[0].trim(), partes[1].trim(), mov);
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public String aCsv() {
        return fecha + "," + ganador + "," + movimientos;
    }

    private static String limpiar(String texto) {
        if (texto == null) {
            return "";
        }
        return texto.replace(',', ' ').replace('\n', ' ').replace('\r', ' ').trim();
    }

    public String getFecha() {
        return fecha;
    }

    public String getGanador() {
        return ganador;
    }

    public int getMovimientos() {
        return movimientos;
    }

    @Override
    public String toString() {
        return fecha + "  |  Ganador: " + ganador + "  |  Movimientos: " + movimientos;
    }
}
