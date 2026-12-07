package damas.ui;

import damas.excepciones.ArchivoPartidaException;
import damas.excepciones.MovimientoInvalidoException;
import damas.modelo.Equipo;
import damas.modelo.Movimiento;
import damas.modelo.Partida;
import damas.modelo.Pieza;
import damas.modelo.Tablero;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;

import java.util.ArrayList;
import java.util.List;

// Todo lo que es el como se ve el juego//

public class VistaJuego extends BorderPane {
    private static final int TAM_CASILLA = 72;
    private static final Color COLOR_CLARA = Color.web("#DEE3E6");
    private static final Color COLOR_OSCURA = Color.web("#8CA2AD");
    private static final Color FICHA_BLANCA = Color.web("#FAFAFA");
    private static final Color FICHA_NEGRA = Color.web("#2B2B2B");

    private final MainApp app;
    private final Partida partida;
    private final StackPane[][] celdas = new StackPane[Tablero.TAMANO][Tablero.TAMANO];

    private final Circle indicadorTurno = new Circle(14);
    private final Label lblTurno = new Label();
    private final Label lblCapturas = new Label();
    private final Label lblMensaje = new Label();

    private Pieza seleccionada;
    private List<Movimiento> destinos = new ArrayList<>();

    public VistaJuego(MainApp app, Partida partida) {
        this.app = app;
        this.partida = partida;
        setPadding(new Insets(16));
        setTop(crearBarraSuperior());
        setCenter(crearTablero());
        setBottom(crearBarraInferior());

        // Si se cargo una partida a mitad de una captura multiple, se continúa con esa pieza//
        if (partida.getPiezaEnCadena() != null) {
            seleccionar(partida.getPiezaEnCadena());
            mostrarMensaje("Captura multiple: sigue con la pieza marcada.", false);
        }
        refrescar();
    }

    // construccion

    private VBox crearBarraSuperior() {
        lblTurno.setFont(Font.font("System", FontWeight.BOLD, 20));
        HBox fila = new HBox(10, indicadorTurno, lblTurno);
        fila.setAlignment(Pos.CENTER_LEFT);
        indicadorTurno.setStroke(Color.GRAY);
        indicadorTurno.setStrokeWidth(2);

        VBox caja = new VBox(6, fila, lblCapturas);
        caja.setPadding(new Insets(0, 0, 10, 0));
        return caja;
    }

    private GridPane crearTablero() {
        GridPane rejilla = new GridPane();
        rejilla.setAlignment(Pos.CENTER);
        for (int f = 0; f < Tablero.TAMANO; f++) {
            for (int c = 0; c < Tablero.TAMANO; c++) {
                final int fila = f;
                final int columna = c;
                StackPane celda = new StackPane();
                celda.setPrefSize(TAM_CASILLA, TAM_CASILLA);
                celda.setOnMouseClicked(e -> alHacerClic(fila, columna));
                celdas[f][c] = celda;
                rejilla.add(celda, c, f);
            }
        }
        return rejilla;
    }

    private VBox crearBarraInferior() {
        lblMensaje.setWrapText(true);
        lblMensaje.setMinHeight(40);

        Button btnGuardar = new Button("Guardar partida");
        btnGuardar.setOnAction(e -> {
            try {
                app.getGestor().guardarPartida(partida);
                mostrarMensaje("Partida guardada.", false);
            } catch (ArchivoPartidaException ex) {
                mostrarMensaje(ex.getMessage(), true);
            }
        });

        Button btnMenu = new Button("Volver al menú");
        btnMenu.setOnAction(e -> app.mostrarMenu());

        HBox botones = new HBox(12, btnGuardar, btnMenu);
        botones.setAlignment(Pos.CENTER);

        VBox caja = new VBox(10, lblMensaje, botones);
        caja.setPadding(new Insets(10, 0, 0, 0));
        caja.setAlignment(Pos.CENTER);
        return caja;
    }

    // interaccion

    private void alHacerClic(int fila, int columna) {
        if (partida.isTerminada()) {
            return;
        }
        Pieza clic = partida.getTablero().getPieza(fila, columna);
        boolean esPropia = clic != null && clic.getEquipo() == partida.getTurno();

        if (seleccionada != null && !(esPropia && partida.getPiezaEnCadena() == null)) {
            intentarMover(fila, columna);
        } else if (esPropia) {
            seleccionar(clic);
        } else {
            deseleccionar();
            mostrarMensaje("Selecciona una de tus piezas.", true);
        }
        refrescar();

        if (partida.isTerminada()) {
            app.mostrarFin(partida);
        }
    }

    private void seleccionar(Pieza pieza) {
        List<Movimiento> validos = partida.movimientosValidos(pieza);
        if (validos.isEmpty()) {
            deseleccionar();
            if (partida.hayCapturaObligatoria()) {
                mostrarMensaje("Tienes una captura obligatoria con otra pieza.", true);
            } else {
                mostrarMensaje("Esa pieza no tiene movimientos disponibles.", true);
            }
            return;
        }
        seleccionada = pieza;
        destinos = validos;
        mostrarMensaje("", false);
    }

    private void deseleccionar() {
        seleccionada = null;
        destinos = new ArrayList<>();
    }

    private void intentarMover(int fila, int columna) {
    try {
        boolean eraPeon = !seleccionada.esDama();   // ¿era peon antes de mover?
        partida.mover(seleccionada.getFila(), seleccionada.getColumna(), fila, columna);

        Pieza movida = partida.getTablero().getPieza(fila, columna);
        boolean seCoronó = eraPeon && movida != null && movida.esDama();

        deseleccionar();
        mostrarMensaje("", false);
        if (partida.getPiezaEnCadena() != null) {
            seleccionar(partida.getPiezaEnCadena());
            mostrarMensaje("¡Captura multiple! Sigue capturando con la misma pieza.", false);
        }
        if (seCoronó) {
            mostrarMensaje("👑 ¡Corona! Tu peon ahora es una dama.", false);
        }
    } catch (MovimientoInvalidoException e) {
        mostrarMensaje(e.getMessage(), true);
    }
}

    // dibujo

    private void refrescar() {
        Tablero tablero = partida.getTablero();
        for (int f = 0; f < Tablero.TAMANO; f++) {
            for (int c = 0; c < Tablero.TAMANO; c++) {
                StackPane celda = celdas[f][c];
                celda.getChildren().clear();

                Rectangle fondo = new Rectangle(TAM_CASILLA, TAM_CASILLA);
                fondo.setFill(tablero.getCasilla(f, c).esOscura() ? COLOR_OSCURA : COLOR_CLARA);
                celda.getChildren().add(fondo);

                Pieza pieza = tablero.getPieza(f, c);
                if (pieza != null) {
                    celda.getChildren().add(crearFicha(pieza));
                } else {
                    Movimiento destino = buscarDestino(f, c);
                    if (destino != null) {
                        Circle marca = new Circle(13, destino.esCaptura() ? Color.CRIMSON : Color.LIMEGREEN);
                        marca.setOpacity(0.9);
                        celda.getChildren().add(marca);
                    }
                }
            }
        }

        Equipo turno = partida.getTurno();
        indicadorTurno.setFill(turno == Equipo.BLANCAS ? FICHA_BLANCA : FICHA_NEGRA);
        lblTurno.setText("Turno de " + partida.getJugadorActual());
        lblCapturas.setText("Capturas — " + partida.getJugador(Equipo.BLANCAS).getNombre() + ": "
                + partida.getJugador(Equipo.BLANCAS).getCapturas() + "   |   "
                + partida.getJugador(Equipo.NEGRAS).getNombre() + ": "
                + partida.getJugador(Equipo.NEGRAS).getCapturas());
    }

    private StackPane crearFicha(Pieza pieza) {
        boolean blanca = pieza.getEquipo() == Equipo.BLANCAS;
        Circle circulo = new Circle(29);
        circulo.setFill(blanca ? FICHA_BLANCA : FICHA_NEGRA);
        boolean elegida = pieza == seleccionada;
        circulo.setStroke(elegida ? Color.GOLD : Color.GRAY);
        circulo.setStrokeWidth(elegida ? 5 : 2);

        StackPane ficha = new StackPane(circulo);
        if (pieza.esDama()) {
            Label corona = new Label(pieza.getSimbolo());
            corona.setFont(Font.font("System", FontWeight.BOLD, 26));
            corona.setTextFill(blanca ? Color.DARKGOLDENROD : Color.GOLD);
            ficha.getChildren().add(corona);
        }
        return ficha;
    }

    private Movimiento buscarDestino(int fila, int columna) {
        for (Movimiento m : destinos) {
            if (m.getDestinoFila() == fila && m.getDestinoColumna() == columna) {
                return m;
            }
        }
        return null;
    }

    private void mostrarMensaje(String texto, boolean error) {
        lblMensaje.setText(texto);
        lblMensaje.setTextFill(error ? Color.FIREBRICK : Color.DARKGREEN);
    }
}
