package org.example.CincuentazoGame.Controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import org.example.CincuentazoGame.Models.*;
import org.example.CincuentazoGame.Views.GameView;

import java.io.IOException;





public class WelcomeController implements IGameLog {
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

        //marked exception
        try {
            GameView gameView = new GameView();
            gameView.startNewGame(game);
            gameView.show();

            Stage currentStage = (Stage) startGameButton.getScene().getWindow();
            currentStage.close();

            logEvent("Starting game");

        } catch (IOException e) {
            e.printStackTrace();
        }
    }



    private void createPlayers() {
        game.getPlayers().clear();

        Player human = new Player("Human");

        game.addPlayer(human);
        game.setHumanPlayer(human);

        for (int i = 1; i < selectedPlayerCount; i++) {
            Player bot = new Player("Bot " + i, i - 1);
            game.addPlayer(bot);
        }

        logEvent("Players created");
    }



    @FXML
    public void instructions() {
        alertBox.showInstructions();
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
