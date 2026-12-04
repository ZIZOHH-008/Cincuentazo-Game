package org.example.CincuentazoGame.Views;

import org.example.CincuentazoGame.Controllers.FinalController;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

/**
 * Represents the final game window, displaying the winner and the game result.
 */
public class FinalView extends Stage {

    /**
     * Creates and initializes the final game window.
     *
     * @param winnerName the name of the player who won the game.
     * @param humanWon indicates whether the human player won.
     * @throws IOException if the FXML file cannot be loaded.
     */
    public FinalView(String winnerName, boolean humanWon) throws IOException {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource(
                        "/org/example/CincuentazoGame/FinalView.fxml"
                )
        );

        Parent root = loader.load();

        FinalController controller = loader.getController();
        controller.setResult(winnerName, humanWon);

        setTitle("Cincuentazo - Game Over");
        setScene(new Scene(root));
        setResizable(false);
    }
}