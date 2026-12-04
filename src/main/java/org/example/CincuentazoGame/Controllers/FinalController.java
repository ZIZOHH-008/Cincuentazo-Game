package org.example.CincuentazoGame.Controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import org.example.CincuentazoGame.Views.WelcomeView;

import java.io.IOException;

/**
 * Controls the final game screen, displaying the winner and handling the exit action.
 */
public class FinalController {

    /**
     * Displays the game result title.
     */
    @FXML
    private Label titleLabel;

    /**
     * Displays additional details about the game result.
     */
    @FXML
    private Label detailLabel;

    /**
     * Updates the final screen with the winner's information.
     *
     * @param winnerName the name of the player who won the game.
     * @param humanWon indicates whether the human player won.
     */
    public void setResult(String winnerName, boolean humanWon) {
        if (humanWon) {
            titleLabel.setText("YOU WIN!");
            detailLabel.setText("Congratulations! You are the last player standing");
        } else {
            titleLabel.setText(winnerName.toUpperCase() + " WINS!");
            detailLabel.setText(winnerName + " is the last player standing");
        }
    }

    /**
     * Closes the final game window and opens the welcome screen.
     * Handles any IOException that occurs while loading the welcome screen.
     */
    @FXML
    private void exitGame() {
        //checked exception
        try {
            new WelcomeView().start(new Stage());

            Stage currentStage = (Stage) titleLabel.getScene().getWindow();
            currentStage.close();

        } catch (IOException exception) {
            exception.printStackTrace();
        }
    }
}