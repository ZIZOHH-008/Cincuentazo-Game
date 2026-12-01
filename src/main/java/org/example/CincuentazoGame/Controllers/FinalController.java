package org.example.CincuentazoGame.Controllers;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class FinalController {
    @FXML private Label titleLabel;
    @FXML private Label detailLabel;



    public void setResult(boolean humanWon) {
        if (humanWon) {
            titleLabel.setText("YOU WIN!");
            detailLabel.setText("Congratulations! You are the last player standing.");
        } else {
            titleLabel.setText("YOU LOSE!");
            detailLabel.setText("You have been eliminated from the game.");
        }
    }


    @FXML
    private void exitApplication() {
    }
}