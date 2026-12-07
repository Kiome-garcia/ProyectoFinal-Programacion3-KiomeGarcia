package damas.ui;

import damas.excepciones.ArchivoPartidaException;
import damas.modelo.Partida;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

// menu principal: nombres de los jugadores, nueva partida, cargar, historial y salir//
public class VistaMenu extends VBox {

    public VistaMenu(MainApp app) {
        super(14);
        setAlignment(Pos.CENTER);
        setPadding(new Insets(30));
        setStyle("-fx-background-color: #0b0f1a;");

        Label titulo = new Label("DAMAS");
        titulo.setFont(Font.font("System", FontWeight.BOLD, 54));
        titulo.setTextFill(Color.web("#C9D6EA"));

        Label etiquetaBlancas = crearEtiqueta("Jugador con las piezas blancas (empieza):");
        TextField txtBlancas = new TextField("Jugador 1");
        txtBlancas.setMaxWidth(280);

        Label etiquetaNegras = crearEtiqueta("Jugador con las piezas negras:");
        TextField txtNegras = new TextField("Jugador 2");
        txtNegras.setMaxWidth(280);

        Label lblMensaje = new Label();
        lblMensaje.setTextFill(Color.SALMON);
        lblMensaje.setWrapText(true);

        Button btnNueva = crearBoton("Nueva partida");
        btnNueva.setOnAction(e -> app.iniciarPartida(txtBlancas.getText(), txtNegras.getText()));

        Button btnCargar = crearBoton("Cargar partida");
        btnCargar.setOnAction(e -> {
            try {
                Partida partida = app.getGestor().cargarPartida();
                app.mostrarJuego(partida);
            } catch (ArchivoPartidaException ex) {
                lblMensaje.setText(ex.getMessage()); // el programa no se cierra
            }
        });

        Button btnHistorial = crearBoton("Historial de partidas");
        btnHistorial.setOnAction(e -> app.mostrarHistorial());

        Button btnSalir = crearBoton("Salir");
        btnSalir.setOnAction(e -> app.salir());

        getChildren().addAll(titulo, etiquetaBlancas, txtBlancas, etiquetaNegras, txtNegras,
                btnNueva, btnCargar, btnHistorial, btnSalir, lblMensaje);
    }

    private Label crearEtiqueta(String texto) {
        Label etiqueta = new Label(texto);
        etiqueta.setTextFill(Color.web("#C9D6EA"));
        return etiqueta;
    }

    private Button crearBoton(String texto) {
        Button boton = new Button(texto);
        boton.setPrefWidth(280);
        boton.setPrefHeight(38);
        return boton;
    }
}
