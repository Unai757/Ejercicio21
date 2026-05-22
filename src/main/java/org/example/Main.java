package org.example;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.TextInputDialog;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.util.Optional;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {

        Button botonEntrada = new Button("Ingresar texto");

        botonEntrada.setOnAction(event -> {
            //Se crea esto para poner texto en el boton escribiendo informacion
            TextInputDialog dialogoTexto = new TextInputDialog();
            dialogoTexto.setTitle("Entrada de datos");
            dialogoTexto.setHeaderText("Introduce información");
            dialogoTexto.setContentText("Escribe algo aquí:");

            Optional<String> resultado = dialogoTexto.showAndWait();
            //Se muestra el texto que se ha ingresado en consola
            resultado.ifPresent(texto -> System.out.println("Texto ingresado en consola: " + texto));
        });

        VBox root = new VBox(botonEntrada);
        root.setAlignment(Pos.CENTER);
        Scene scene = new Scene(root, 300, 200);

        primaryStage.setTitle("Ejercicio 21 - Diálogo de Entrada");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}