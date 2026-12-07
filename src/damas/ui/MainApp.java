package damas.ui;

import damas.excepciones.ArchivoPartidaException;
import damas.modelo.Partida;
import damas.persistencia.GestorArchivos;
import damas.persistencia.RegistroPartida;
import javafx.application.Application;
import javafx.application.Platform;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.nio.file.Path;

//Ventana principal: cambia entre menu, juego, fin de partida y  historial//
public class MainApp extends Application {
    private final GestorArchivos gestor = new GestorArchivos(Path.of("partida_guardada.dat"), Path.of("historial.csv"));
    private final Gestormusica musica = new Gestormusica();
    private Stage stage;
    private Scene escena;

    @Override
    public void start(Stage primaryStage) {
        this.stage = primaryStage;
        stage.setTitle("Damas");
        mostrarMenu();
        stage.show();
    }

    private void mostrar(Parent raiz) {
        if (escena == null) {
            escena = new Scene(raiz, 680, 800);
            stage.setScene(escena);
        } else {
            escena.setRoot(raiz);
        }
    }

    public GestorArchivos getGestor() {
        return gestor;
    }

    public void mostrarMenu() {
    musica.reproducir("recursos/menu.mp3", true);
    mostrar(new VistaMenu(this));
}

    public void iniciarPartida(String nombreBlancas, String nombreNegras) {
        mostrarJuego(new Partida(nombreBlancas, nombreNegras));
    }

    public void mostrarJuego(Partida partida) {
    musica.reproducir("recursos/tablero1.mp3", true);
    mostrar(new VistaJuego(this, partida));
}

    //Registra la partida en el historial CSV y muestra la pantalla de fin//
    public void mostrarFin(Partida partida) {
        String aviso = "";
        try {
            gestor.registrarPartida(RegistroPartida.nuevo(partida.getNombreGanador(), partida.getTurnosJugados()));
        } catch (ArchivoPartidaException e) {
            aviso = e.getMessage(); // el juego sigue aunque falle el historial
        }
        musica.reproducir("recursos/Victoria.mp3", false);
        mostrar(new VistaFin(this, partida, aviso));
    }

    public void mostrarHistorial() {
        mostrar(new VistaHistorial(this));
    }

   public void salir() {
    musica.detener();
    Platform.exit();
}
}
