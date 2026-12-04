package org.example.CincuentazoGame.Controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import org.example.CincuentazoGame.Models.*;
import org.example.CincuentazoGame.Views.GameView;

import java.io.IOException;





/**
 * Controls the welcome screen and manages the initialization of a new game.
 */
public class WelcomeController implements IGameLog {

    /**
     * Button used to start the game.
     */
    @FXML
    private Button startGameButton;

    /**
     * Stores the number of machine players selected by the user.
     */
    private int selectedPlayerCount = 0;

    /**
     * Manages the game instance.
     */
    private Game game = new Game();

    /**
     * Provides information dialogs for the welcome screen.
     */
    private final IAlertBox alertBox = new AlertBox();

    /**
     * Initializes the welcome screen and assigns the start game action to the button.
     */
    @FXML
    private void initialize() {
        startGameButton.setOnAction(event -> startGame());
    }

    /**
     * Validates the selected player count and starts a new game.
     * Displays an information dialog if the selection is invalid.
     * Handles any IOException that occurs while loading the game view.
     */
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

        //checked exception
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


    /**
     * Creates the human player and the selected number of machine players.
     */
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

    /**
     * Displays the instructions for playing Cincuentazo.
     */
    @FXML
    public void instructions() {
        alertBox.showInstructions();
    }

    /**
     * Selects two players and displays a confirmation message.
     */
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

    /**
     * Selects three players and displays a confirmation message.
     */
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

    /**
     * Selects four players and displays a confirmation message.
     */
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
