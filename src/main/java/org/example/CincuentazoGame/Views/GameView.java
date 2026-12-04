package org.example.CincuentazoGame.Views;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.stage.Stage;
import org.example.CincuentazoGame.Controllers.GameController;
import org.example.CincuentazoGame.Models.Game;
import org.example.CincuentazoGame.Models.Hand;
import org.example.CincuentazoGame.Models.Player;

import java.io.IOException;



/**
 * Represents the game window and manages the visual components displayed during gameplay.
 */
public class GameView extends Stage {

    /** Controller responsible for managing the game interface and its interactions. */
    private GameController controller;

    /** Displays the last card played on the table. */
    private ImageView imageLastCard;

    /** Displays the cards in the human player's hand. */
    private ImageView[] cardImages;

    /** Displays the current sum of the cards played. */
    private Label labelSum;

    /** Displays whose turn it is. */
    private Label labelTurn;

    /** Contains the status information for each machine player. */
    private Node[] botStatusBoxes;

    /** Displays the cards belonging to the machine players. */
    private ImageView[] botCards;

    /**
     * Creates the game window, loads its FXML layout, and initializes its visual components.
     *
     * @throws IOException if the FXML file cannot be loaded.
     */
    public GameView() throws IOException {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/org/example/CincuentazoGame/GameView.fxml")
        );

        Parent root = loader.load();
        controller = loader.getController();

        controller.setGameView(this);

        imageLastCard = controller.getImageLastCard();
        cardImages = controller.getCardImages();
        labelSum = controller.getLabelSum();
        labelTurn = controller.getLabelTurn();
        botStatusBoxes = controller.getBotStatusBoxes();
        botCards = controller.getBotCards();

        setTitle("Cincuentazo");
        setScene(new Scene(root));
        setResizable(false);
        sizeToScene();
    }

    /**
     * Initializes a new game by assigning the game instance to the controller.
     *
     * @param game game instance to be displayed and managed.
     */
    public void startNewGame(Game game) {
        controller.setGame(game);
    }

    /**
     * Updates the game interface to reflect the current game state.
     *
     * @param game game instance containing the current state of the game.
     */
    public void updateGameView(Game game) {
        updatePlayerCards(game.getHumanPlayer().getHand());
        updateTable(game);
        updateTurnLabel(game);
    }


    /**
     * Updates the table display with the last card played and the current sum.
     *
     * @param game game instance containing the current table state.
     */
    public void updateTable(Game game) {
        imageLastCard.setImage(
                CardImage.getCardImage(game.getTableCard())
        );

        labelSum.setText(
                String.valueOf(game.getTableSum())
        );
    }

    /**
     * Updates the cards displayed in the human player's hand.
     * Empty image slots are cleared when the player has fewer cards than available slots.
     *
     * @param hand hand containing the cards to be displayed.
     */
    public void updatePlayerCards(Hand hand) {

        for (int i = 0; i < cardImages.length; i++) {

            if (i < hand.getSize()) {
                cardImages[i].setImage(
                        CardImage.getCardImage(hand.getCard(i))
                );
            } else {
                cardImages[i].setImage(null);
            }
        }
    }

    /**
     * Updates the turn label to indicate whether it is the human player's or a machine player's turn.
     *
     * @param game game instance used to identify the current player.
     */
    public void updateTurnLabel(Game game) {
        Player currentPlayer = game.getCurrentPlayer();

        if (currentPlayer == game.getHumanPlayer()) {
            labelTurn.setText("You");
            return;
        }

        int botNumber = currentPlayer.getBotViewIndex() + 1;

        labelTurn.setText("Bot " + botNumber);
    }

    /**
     * Updates the visibility of the machine players' status boxes based on the total number of players.
     *
     * @param playerCount total number of players in the game, including the human player.
     */
    public void updateBotVisibility(int playerCount) {

        for (int i = 0; i < botStatusBoxes.length; i++) {
            boolean visible = playerCount >= i + 2;

            botStatusBoxes[i].setVisible(visible);
            botStatusBoxes[i].setManaged(visible);
        }
    }


    /**
     * Updates the deck counter displayed in the game interface.
     *
     * @param game game instance used to retrieve the number of remaining cards.
     * @param numberCardsDeck text field where the remaining card count is displayed.
     */
    public void updateDeckCounter(Game game, TextField numberCardsDeck) {
        numberCardsDeck.setText(String.valueOf(game.getRemainCards()));
    }

    /**
     * Hides the card displayed for a machine player.
     *
     * @param botIndex index of the machine player's card in the botCards array.
     */
    public void hideBotCard(int botIndex) {
        botCards[botIndex].setVisible(false);
        botCards[botIndex].setManaged(false);
    }

    /**
     * Shows the card displayed for a machine player.
     *
     * @param botIndex index of the machine player's card in the botCards array.
     */
    public void showBotCard(int botIndex) {
        botCards[botIndex].setVisible(true);
        botCards[botIndex].setManaged(true);
    }

    /**
     * Hides the card and status box associated with a machine player.
     * Does nothing if the provided index is outside the valid range.
     *
     * @param botIndex index of the machine player in the botCards and botStatusBoxes arrays.
     */
    public void hideBotPlayer(int botIndex) {
        if (botIndex < 0 || botIndex >= botCards.length) {
            return;
        }

        botCards[botIndex].setVisible(false);
        botCards[botIndex].setManaged(false);

        botStatusBoxes[botIndex].setVisible(false);
        botStatusBoxes[botIndex].setManaged(false);
    }

    /**
     * Hides all cards belonging to the human player and clears their images.
     */
    public void hideHumanCards() {
        for (ImageView cardImage : cardImages) {
            cardImage.setImage(null);
            cardImage.setVisible(false);
            cardImage.setManaged(false);
        }
    }

    /**
     * Updates the game window title to display the remaining time.
     *
     * @param seconds remaining time in seconds.
     */
    public void updateTimer(int seconds) {
        setTitle(String.format("Cincuentazo - %02d:%02d", seconds / 60, seconds % 60));
    }

    /**
     * Exits the current game and opens the welcome window.
     * Handles any IOException that occurs while loading the welcome view.
     */
    public void exitGame() {
        try {
            new WelcomeView().start(new Stage());
            close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}