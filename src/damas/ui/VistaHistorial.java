package damas.ui;

import damas.excepciones.ArchivoPartidaException;
import damas.persistencia.RegistroPartida;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.util.List;

// Muestra el historial de partidas leído del archivo CSV//
public class VistaHistorial extends VBox {

    public VistaHistorial(MainApp app) {
        super(14);
        setAlignment(Pos.CENTER);
        setPadding(new Insets(30));
        setStyle("-fx-background-color: #0b0f1a;");

        Label titulo = new Label("Historial de partidas");
        titulo.setFont(Font.font("System", FontWeight.BOLD, 32));
        titulo.setTextFill(Color.web("#C9D6EA"));

        ListView<String> lista = new ListView<>();
        lista.setPrefHeight(500);

        Label lblMensaje = new Label();
        lblMensaje.setTextFill(Color.SALMON);

        try {
            List<RegistroPartida> registros = app.getGestor().leerHistorial();
            for (RegistroPartida registro : registros) {
                lista.getItems().add(registro.toString());
            }
            if (registros.isEmpty()) {
                lblMensaje.setText("Todavía no hay partidas registradas.");
                lblMensaje.setTextFill(Color.web("#C9D6EA"));
            }
        } catch (ArchivoPartidaException e) {
            lblMensaje.setText(e.getMessage());
        }

        Button btnVolver = new Button("Volver al menu");
        btnVolver.setPrefWidth(260);
        btnVolver.setOnAction(e -> app.mostrarMenu());

        getChildren().addAll(titulo, lista, lblMensaje, btnVolver);
    }
}
