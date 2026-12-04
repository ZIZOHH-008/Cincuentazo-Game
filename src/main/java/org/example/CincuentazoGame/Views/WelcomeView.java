package org.example.CincuentazoGame.Views;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Represents the welcome window of the game and initializes its graphical interface.
 */
public class WelcomeView extends Application {

    /**
     * Loads the welcome screen and displays it in the specified stage.
     *
     * @param stage the primary stage where the welcome scene will be displayed.
     * @throws IOException if the FXML file cannot be loaded.
     */
    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(
                WelcomeView.class.getResource("/org/example/CincuentazoGame/WelcomeView.fxml")
        );

        Scene scene = new Scene(fxmlLoader.load(), 950, 650);
        stage.setTitle("50azo Game");
        stage.setResizable(false);
        stage.setScene(scene);
        stage.show();
    }
}

