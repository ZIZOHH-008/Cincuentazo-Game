package org.example.CincuentazoGame.Views;

import org.example.CincuentazoGame.Controllers.FinalController;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

public class FinalView extends Stage {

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