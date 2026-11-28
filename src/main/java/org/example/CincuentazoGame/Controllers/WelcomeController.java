package org.example.CincuentazoGame.Controllers;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import org.example.CincuentazoGame.Models.*;
import org.example.CincuentazoGame.Views.GameView;

import java.io.IOException;





public class WelcomeController implements IGameLog {
    @FXML private Button players2Button;
    @FXML private Button players3Button;
    @FXML private Button players4Button;
    @FXML private Button rulesButtonWelcome;
    @FXML private Button startGameButton;

    private int selectedPlayerCount = 0;

    private Game game = new Game();
    private final IAlertBox alertBox = new AlertBox();



    @FXML
    private void initialize() {
        startGameButton.setOnAction(event -> startGame());
    }



    @FXML
    private void startGame() {

        if (selectedPlayerCount == 0) {
            alertBox.showInformationBox(
                    "Players not selected",
                    "Select the number of players",
                    "You must select the number of players before starting the game."
            );
            return;
        }

        createPlayers();

        if (game.getPlayers().isEmpty()) {
            alertBox.showInformationBox(
                    "Invalid game",
                    "No players available",
                    "The game cannot start without players."
            );
            return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(
                    getClass().getResource("/org/example/CincuentazoGame/GameView.fxml")
            );

            Parent root = loader.load(); //Build Elements of FXML

            GameController gameController = loader.getController(); //Get Controller of FXML
            gameController.setGame(game); //instance of "game" passes to GameController (game has players vector)
            //Executes "game.dealInitialCards()" and put the first card on the table

            Stage gameStage = new Stage();
            gameStage.setScene(new Scene(root));
            gameStage.show();   //Create Windows

            Stage currentStage = (Stage) startGameButton.getScene().getWindow();
            currentStage.close();   //Close WelcomeView

            logEvent("Starting game");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }




    private void createPlayers() {
        game.getPlayers().clear();

        game.addPlayer((new Player("Human")));

        for (int i = 1; i < selectedPlayerCount; i++) {
            game.addPlayer(new Player("CPU " + i));
        }

        logEvent("Players created");
    }





    @FXML
    private void select2players() {
        selectedPlayerCount = 2;
        logEvent("2 Players Selected");

        alertBox.showInformationBox(
                "Players",
                "Information",
                "Number of players selected in game: 2"
        );
    }

    @FXML
    private void select3players() {
        selectedPlayerCount = 3;
        logEvent("3 Players Selected");

        alertBox.showInformationBox(
                "Players",
                "Information",
                "Number of players selected in game: 3"
        );
    }

    @FXML
    private void select4players() {
        selectedPlayerCount = 4;
        logEvent("4 Players Selected");

        alertBox.showInformationBox(
                "Players",
                "Information",
                "Number of players selected in game: 4"
        );
    }
}
