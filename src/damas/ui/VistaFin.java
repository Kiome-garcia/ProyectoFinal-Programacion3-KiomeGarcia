package damas.ui;

import damas.modelo.Equipo;
import damas.modelo.Partida;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

// Pantalla de fin de partida: anuncia al ganador y permite reiniciar o volver al menu.//
public class VistaFin extends VBox {

    public VistaFin(MainApp app, Partida partida, String avisoHistorial) {
        super(16);
        setAlignment(Pos.CENTER);
        setPadding(new Insets(30));
        setStyle("-fx-background-color: #0b0f1a;");

        Label titulo = new Label("¡Fin de la partida!");
        titulo.setFont(Font.font("System", FontWeight.BOLD, 40));
        titulo.setTextFill(Color.web("#C9D6EA"));

        Label ganador = new Label("Ganador: " + partida.getJugador(partida.getGanador()));
        ganador.setFont(Font.font("System", FontWeight.BOLD, 26));
        ganador.setTextFill(Color.GOLD);

        Label detalle = new Label("Turnos jugados: " + partida.getTurnosJugados()
                + "   |   Capturas: " + partida.getJugador(Equipo.BLANCAS).getNombre() + " "
                + partida.getJugador(Equipo.BLANCAS).getCapturas() + " - "
                + partida.getJugador(Equipo.NEGRAS).getNombre() + " "
                + partida.getJugador(Equipo.NEGRAS).getCapturas());
        detalle.setTextFill(Color.web("#C9D6EA"));

        Button btnReiniciar = new Button("Jugar de nuevo");
        btnReiniciar.setPrefWidth(260);
        btnReiniciar.setOnAction(e -> app.iniciarPartida(
                partida.getJugador(Equipo.BLANCAS).getNombre(),
                partida.getJugador(Equipo.NEGRAS).getNombre()));

        Button btnMenu = new Button("Volver al menu");
        btnMenu.setPrefWidth(260);
        btnMenu.setOnAction(e -> app.mostrarMenu());

        getChildren().addAll(titulo, ganador, detalle, btnReiniciar, btnMenu);

        if (avisoHistorial != null && !avisoHistorial.isEmpty()) {
            Label aviso = new Label("Aviso: " + avisoHistorial);
            aviso.setTextFill(Color.SALMON);
            aviso.setWrapText(true);
            getChildren().add(aviso);
        }
    }
}
