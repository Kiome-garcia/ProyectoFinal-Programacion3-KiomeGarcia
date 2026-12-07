package damas.persistencia;

import damas.excepciones.ArchivoPartidaException;
import damas.modelo.Partida;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

//
 //Guarda y carga la partida (serializacion) y el historial (CSV).
 //Todos los errores de archivo se convierten en ArchivoPartidaException
 // para que la interfaz los muestre sin que el programa se cierre.
 //
public class GestorArchivos {
    private static final String ENCABEZADO_CSV = "fecha,ganador,movimientos";

    private final Path archivoPartida;
    private final Path archivoHistorial;

    public GestorArchivos(Path archivoPartida, Path archivoHistorial) {
        this.archivoPartida = archivoPartida;
        this.archivoHistorial = archivoHistorial;
    }

    // serializacion

    public void guardarPartida(Partida partida) throws ArchivoPartidaException {
        try (ObjectOutputStream salida = new ObjectOutputStream(Files.newOutputStream(archivoPartida))) {
            salida.writeObject(partida);
        } catch (IOException e) {
            throw new ArchivoPartidaException("No se pudo guardar la partida: " + e.getMessage(), e);
        }
    }

    public Partida cargarPartida() throws ArchivoPartidaException {
        if (!Files.exists(archivoPartida)) {
            throw new ArchivoPartidaException("No hay ninguna partida guardada.");
        }
        try (ObjectInputStream entrada = new ObjectInputStream(Files.newInputStream(archivoPartida))) {
            Object objeto = entrada.readObject();
            if (!(objeto instanceof Partida)) {
                throw new ArchivoPartidaException("El archivo no contiene una partida valida.");
            }
            return (Partida) objeto;
        } catch (IOException | ClassNotFoundException | RuntimeException e) {
            throw new ArchivoPartidaException("El archivo de la partida esta dañado y no se pudo cargar.", e);
        }
    }

    // historial CSV

    public void registrarPartida(RegistroPartida registro) throws ArchivoPartidaException {
        boolean archivoNuevo = !Files.exists(archivoHistorial);
        try (BufferedWriter escritor = Files.newBufferedWriter(archivoHistorial, StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, StandardOpenOption.APPEND)) {
            if (archivoNuevo) {
                escritor.write(ENCABEZADO_CSV);
                escritor.newLine();
            }
            escritor.write(registro.aCsv());
            escritor.newLine();
        } catch (IOException e) {
            throw new ArchivoPartidaException("No se pudo guardar el historial: " + e.getMessage(), e);
        }
    }

    // Lee el historial. Si el archivo no existe devuelve una lista vacía; las lineas dañadas se ignoran. //
    public List<RegistroPartida> leerHistorial() throws ArchivoPartidaException {
        List<RegistroPartida> lista = new ArrayList<>();
        if (!Files.exists(archivoHistorial)) {
            return lista;
        }
        try (BufferedReader lector = Files.newBufferedReader(archivoHistorial, StandardCharsets.UTF_8)) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                RegistroPartida registro = RegistroPartida.desdeCsv(linea); // el encabezado y las lineas rotas dan null
                if (registro != null) {
                    lista.add(registro);
                }
            }
        } catch (IOException e) {
            throw new ArchivoPartidaException("No se pudo leer el historial: " + e.getMessage(), e);
        }
        return lista;
    }
}
