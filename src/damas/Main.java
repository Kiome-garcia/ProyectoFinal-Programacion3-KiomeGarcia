package damas;

import damas.ui.MainApp;
import javafx.application.Application;

// Punto de entrada esta separado de MainApp para evitar el error "JavaFX runtime components are missing". //
public class Main {
    public static void main(String[] args) {
        Application.launch(MainApp.class, args);
    }
}
