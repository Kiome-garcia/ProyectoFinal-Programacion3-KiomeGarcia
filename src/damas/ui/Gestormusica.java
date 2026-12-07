package damas.ui;

import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;

import java.io.File;

// Reproduce una musica a la vez. Si falta el archivo, el juego sigue sin sonido.//
public class Gestormusica {
    private MediaPlayer reproductor;

    public void reproducir(String ruta, boolean repetir) {
        detener();
        File archivo = new File(ruta);
        if (!archivo.exists()) {
            System.out.println("No se encontró la musica: " + ruta);
            return;
        }
        try {
            reproductor = new MediaPlayer(new Media(archivo.toURI().toString()));
            if (repetir) {
                reproductor.setCycleCount(MediaPlayer.INDEFINITE);
            }
            reproductor.setVolume(0.5);
            reproductor.play();
        } catch (Exception e) {
            System.out.println("No se pudo reproducir la musica: " + e.getMessage());
            reproductor = null;
        }
    }

    public void detener() {
        if (reproductor != null) {
            reproductor.stop();
            reproductor.dispose();
            reproductor = null;
        }
    }
}