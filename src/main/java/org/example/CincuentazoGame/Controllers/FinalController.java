package org.example.CincuentazoGame.Controllers;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import org.example.CincuentazoGame.Views.WelcomeView;

import java.io.IOException;

public class FinalController {
    @FXML private Label titleLabel;
    @FXML private Label detailLabel;



    public void setResult(String winnerName, boolean humanWon) {
        if (humanWon) {
            titleLabel.setText("YOU WIN!");
            detailLabel.setText("Congratulations! You are the last player standing");
        } else {
            titleLabel.setText(winnerName.toUpperCase() + " WINS!");
            detailLabel.setText(winnerName + " is the last player standing");
        }
    }


    @FXML
    private void exitGame() {
        //marked exception
        try {
            new WelcomeView().start(new Stage());

            Stage currentStage = (Stage) titleLabel.getScene().getWindow();
            currentStage.close();

        } catch (IOException exception) {
            exception.printStackTrace();
        }
    }
}