package org.example.CincuentazoGame.Controllers;

import javafx.animation.PauseTransition;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.util.Duration;
import org.example.CincuentazoGame.Models.*;
import org.example.CincuentazoGame.Views.FinalView;
import org.example.CincuentazoGame.Views.GameView;
import org.example.CincuentazoGame.Threads.BotTurnThread;
import org.example.CincuentazoGame.Threads.GameTimerThread;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Random;


/**
 * Controls the game interface and manages the interactions between the player,
 * the game model, and the game view.
 */
public class GameController {

    /** Status containers for the three machine players. */
    @FXML private VBox boxBot1Status;
    @FXML private VBox boxBot2Status;
    @FXML private VBox boxBot3Status;

    /** Buttons associated with the four cards in the human player's hand. */
    @FXML private Button button1Card;
    @FXML private Button button2Card;
    @FXML private Button button3Card;
    @FXML private Button button4Card;

    /** Button used to draw a card from the deck. */
    @FXML private Button buttonDeck;

    /** Image views displaying the cards of the machine players. */
    @FXML private ImageView cardBot1;
    @FXML private ImageView cardBot2;
    @FXML private ImageView cardBot3;

    /** Image views displaying the cards in the human player's hand and the last card played. */
    @FXML private ImageView image1Card;
    @FXML private ImageView image2Card;
    @FXML private ImageView image3Card;
    @FXML private ImageView image4Card;
    @FXML private ImageView imageLastCard;

    /** Button used to exit the game. */
    @FXML private Button exitButton;

    /** Button used to display the game instructions. */
    @FXML private Button helpButtom;

    /** Displays the current sum of the cards on the table. */
    @FXML private Label labelSum;

    /** Displays the current player's turn. */
    @FXML private Label labelTurn;

    /** Displays the number of cards remaining in the deck. */
    @FXML private TextField numberCardsDeck;

    /** Displays information about the selected card. */
    @FXML private TextField selectedCardField;

    /** Button used to play the selected card. */
    @FXML private Button playCardButton;

    /** Game model managed by this controller. */
    private Game game;

    /** Card currently selected by the human player. */
    private Card selectedCard;

    /** Random number generator used for random game operations. */
    private Random random = new Random();

    /** Indicates whether the current player has already played a card. */
    private boolean cardPlayed = false;

    /** View associated with this controller. */
    private GameView gameView;

    /** Provides information dialogs for the game interface. */
    private final AlertBox alertBox = new AlertBox();

    /** Thread responsible for managing machine player turns. */
    private BotTurnThread botTurnThread;

    /** Thread responsible for managing the game timer. */
    private GameTimerThread timerThread;

    /** Transition used to delay the game-ending process. */
    private PauseTransition finishGameDelay;

    /** Indicates whether the game is currently being exited. */
    private boolean exiting;



    /**
     * Initializes the game interface by assigning actions to the buttons.
     */
    @FXML
    private void initialize() {
        button1Card.setOnAction(event -> selectCard(0));
        button2Card.setOnAction(event -> selectCard(1));
        button3Card.setOnAction(event -> selectCard(2));
        button4Card.setOnAction(event -> selectCard(3));

        playCardButton.setOnAction(event -> playSelectedCard());
        buttonDeck.setOnAction(event -> takeCard());
        exitButton.setOnAction(event -> exitGame());
    }

    /**
     * Sets up a new game and initializes its interface.
     * Deals the initial cards, updates the displayed game information,
     * and starts the timer and the first turn.
     *
     * @param game game instance to be managed by the controller.
     */
    public void setGame(Game game) {
        game.setGameFinished(false);
        this.game = game;

        game.dealInitialCards();
        gameView.updateDeckCounter(game, numberCardsDeck);

        gameView.updateTurnLabel(game);
        gameView.updateGameView(game);
        gameView.updateBotVisibility(game.getPlayers().size());

        startTimer();
        startNextTurn();
    }

    /**
     * Associates this controller with its corresponding game view.
     *
     * @param gameView game view controlled by this controller.
     */
    //Connect Controller to the view to avoid creating another window
    public void setGameView(GameView gameView) {
        this.gameView = gameView;
    }



    /**
     * Selects a card from the human player's hand.
     * Checks whether the card can be played without exceeding 50.
     * If valid, stores the selected card, calculates its value,
     * and highlights the corresponding button.
     *
     * @param cardIndex index of the card to select in the player's hand.
     */
    private void selectCard(int cardIndex) {
        if (game == null || cardPlayed) {
            return;
        }

        Player player = game.getHumanPlayer();
        if (game.getCurrentPlayer() != player) {
            return;
        }

        Hand hand = player.getHand();
        if (cardIndex >= hand.getSize()) {
            return;
        }

        Card card = hand.getCard(cardIndex);

        if (!game.getPlayableCards(player).contains(card)) {
            alertBox.showInformationBox(
                    "Invalid card",
                    "You can not play this card",
                    "You can not select this card because it would exceed 50"
            );
            return;
        }

        selectedCard = hand.getCard(cardIndex);

        int aceValue = 10;
        if (selectedCard.getLetterNumber().equals("A")) {
            if (game.getTableSum() + 10 > 50) {
                aceValue = 1;
            }
        }
        int cardValue = game.getCardValue(selectedCard, aceValue);

        selectedCardField.setText(String.valueOf(cardValue));
        highlightSelectedCard(cardIndex);
    }

    /**
     * Returns the buttons associated with the human player's cards.
     *
     * @return array containing the four card buttons.
     */
    private Button[] getCardButtons() {
        return new Button[] {button1Card, button2Card, button3Card, button4Card};
    }

    /**
     * Highlights the button corresponding to the selected card.
     * Clears any previous selection highlight before applying the new one.
     *
     * @param cardIndex index of the selected card.
     */
    private void highlightSelectedCard(int cardIndex) {
        clearSelectedHighlight();
        getCardButtons()[cardIndex].getStyleClass().add("selected-card");
    }

    /**
     * Removes the selection highlight from all card buttons.
     */
    private void clearSelectedHighlight() {
        for (Button button : getCardButtons()) {
            button.getStyleClass().remove("selected-card");
        }
    }

    /**
     * Plays the currently selected card.
     * Determines the appropriate value for an Ace, attempts to play the card,
     * and updates the game interface if the play is successful.
     */
    private void playSelectedCard() {
        if (game == null || selectedCard == null || cardPlayed) {
            return;
        }

        Player player = game.getCurrentPlayer();

        int aceValue = 1;
        if (selectedCard.getLetterNumber().equals("A")) {
            aceValue = game.getAceValue();
        }

        boolean played = game.playCard(player, selectedCard, aceValue);

        if (!played) {
            return;
        }

        cardPlayed = true;

        selectedCard = null;
        selectedCardField.clear();
        clearSelectedHighlight();

        gameView.updateGameView(game);
    }

    /**
     * Starts the next player's turn.
     * Checks whether the round is active, eliminates players who have no playable
     * cards, updates the interface, and starts the bot's turn when necessary.
     */
    private void startNextTurn() {
        // Avoid continuing when the game has finished
        if (game == null || exiting || game.isGameFinished()) {
            return;
        }

        if (!game.isRoundActive()) {
            finishGame();
            return;
        }

        Player currentPlayer = game.getCurrentPlayer();

        if (game.getPlayableCards(currentPlayer).isEmpty()) {
            boolean eliminated = game.checkPlayerElimination(currentPlayer);

            if (eliminated) {
                if (currentPlayer == game.getHumanPlayer()) {
                    gameView.hideHumanCards();

                    Platform.runLater(() -> {
                        alertBox.showInformationBox(
                                "Player eliminated",
                                "You have been eliminated!",
                                "The bots will continue playing until a winner is determined."
                        );
                    });
                } else {
                    gameView.hideBotPlayer(currentPlayer.getBotViewIndex());
                }

                gameView.updateDeckCounter(game, numberCardsDeck);
                gameView.updateGameView(game);

                if (!game.isRoundActive()) {
                    finishGame();
                    return;
                }

                startNextTurn();
                return;
            }
        }

        if (currentPlayer == game.getHumanPlayer()) {
            return;
        }

        startBotTurn();
    }

    /**
     * Draws a card for the human player after a successful play.
     * Updates the deck counter and game interface, advances the turn,
     * and starts the next player's turn.
     */
    private void takeCard() {
        if (game == null || !cardPlayed) {
            return;
        }

        Player player = game.getCurrentPlayer();

        if (player != game.getHumanPlayer()) {
            return;
        }

        boolean drawn = game.drawCard(player);

        if (!drawn) {
            return;
        }
        gameView.updateDeckCounter(game, numberCardsDeck);

        cardPlayed = false;
        gameView.updateGameView(game);
        game.advanceTurn();
        gameView.updateTurnLabel(game);
        startNextTurn();
    }

    /**
     * Schedules the current bot's turn after a random delay.
     * Checks whether the game is still active and ensures that
     * the current player is a bot before starting its turn thread.
     */
    private void startBotTurn() {
        //Avoid a continuing when the game has finished
        if (exiting || game.isGameFinished()) {
            return;
        }

        Player currentPlayer = game.getCurrentPlayer();

        if (currentPlayer == game.getHumanPlayer()) {
            return;
        }

        int botIndex = currentPlayer.getBotViewIndex();

        botTurnThread = new BotTurnThread(getRandomDelay(), () -> {
            botTurnThread = null;
            playBotCard(botIndex);
        });
        botTurnThread.start();
    }

    /**
     * Selects and plays a random playable card for the current bot.
     * Updates the game interface and initiates the process of drawing
     * a replacement card after a successful play.
     *
     * @param botIndex index used to identify the bot in the game interface.
     */
    private void playBotCard(int botIndex) {
        //Avoid a continuing when the game has finished
        if (exiting || game.isGameFinished()) {
            return;
        }

        Player bot = game.getCurrentPlayer();

        ArrayList<Card> playableCards = game.getPlayableCards(bot);

        if (playableCards.isEmpty()) {
            startNextTurn();
            return;
        }

        int cardIndex = random.nextInt(playableCards.size());
        Card selectedCard = playableCards.get(cardIndex);

        int aceValue = 10;
        if (selectedCard.getLetterNumber().equals("A")) {
            aceValue = game.getAceValue();
        }

        boolean played = game.playCard(bot, selectedCard, aceValue);

        if (!played) {
            return;
        }

        gameView.hideBotCard(botIndex);
        gameView.updateTable(game);

        takeBotCard(botIndex);
    }

    /**
     * Schedules the current bot to draw a replacement card after a random delay.
     * Updates the deck counter and bot visibility, advances the turn,
     * and starts the next player's turn.
     *
     * @param botIndex index used to identify the bot in the game interface.
     */
    private void takeBotCard(int botIndex) {
        //Avoid a continuing when the game has finished
        if (exiting || game.isGameFinished()) {
            return;
        }

        botTurnThread = new BotTurnThread(getRandomDelay(), () -> {
            botTurnThread = null;

            if (exiting || game.isGameFinished()) {
                return;
            }

            Player bot = game.getCurrentPlayer();

            boolean drawn = game.drawCard(bot);

            if (!drawn) {
                return;
            }

            gameView.updateDeckCounter(game, numberCardsDeck);
            gameView.showBotCard(botIndex);

            game.advanceTurn();
            gameView.updateTurnLabel(game);

            startNextTurn();
        });
        botTurnThread.start();
    }

    /**
     * Generates a random delay between 2000 and 4000 milliseconds.
     *
     * @return random delay in milliseconds.
     */
    private int getRandomDelay() {
        return 2000 + random.nextInt(2001);
    }



    /**
     * Starts the game timer after stopping any previously running timer.
     * Updates the displayed timer through the game view.
     */
    //Second thread: counts the seconds of the game
    private void startTimer() {
        stopTimer();
        timerThread = new GameTimerThread(seconds -> gameView.updateTimer(seconds));
        timerThread.start();
    }

    /**
     * Stops the game timer and clears its reference.
     */
    private void stopTimer() {
        if (timerThread != null) {
            timerThread.cancel();
            timerThread = null;
        }
    }



    /**
     * Stops the game timer, cancels the bot turn thread,
     * and stops the delay before displaying the final screen.
     */
    //Cancels the threads and the final-screen delay
    public void stopBotTurn() {
        stopTimer();

        if (botTurnThread != null) {
            botTurnThread.cancel();
            botTurnThread = null;
        }

        if (finishGameDelay != null) {
            finishGameDelay.stop();
            finishGameDelay = null;
        }
    }


    /**
     * Ends the game and prepares the final screen.
     * Stops the game processes, determines the winner, and schedules
     * the final screen to appear after a three-second delay.
     */
    private void finishGame() {
        //prevent from ending the game more than once
        if (game.isGameFinished() || exiting) {
            return;
        }

        game.setGameFinished(true);
        stopBotTurn();

        Player winner = game.detWinner();

        if (winner == null) {
            return;
        }

        boolean humanWon = (winner == game.getHumanPlayer());
        String winnerName = winner.getName();

        finishGameDelay = new PauseTransition(Duration.seconds(3));

        finishGameDelay.setOnFinished(event -> {
            finishGameDelay = null;

            if (exiting) {
                return;
            }

            //checked exception
            try {
                FinalView finalView = new FinalView(winnerName, humanWon);

                gameView.close();
                finalView.show();

            } catch (IOException exception) {
                exception.printStackTrace();
            }
        });

        finishGameDelay.play();
    }

    /**
     * Exits the game and stops its running processes.
     * Prevents repeated exit operations and closes the game view.
     */
    public void exitGame() {
        if (exiting) {
            return;
        }
        exiting = true;
        stopBotTurn();

        gameView.exitGame();
    }

    /**
     * Displays the game instructions.
     */
    public void instructions() {
        alertBox.showInstructions();
    }



    /**
     * Returns the image view displaying the last card played.
     *
     * @return image view of the last card played.
     */
    //Getters of the elements (avoid another constructor in GameView)
    public ImageView getImageLastCard() {
        return imageLastCard;
    }

    /**
     * Returns the image views associated with the human player's cards.
     *
     * @return array containing the four human card image views.
     */
    public ImageView[] getCardImages() {
        return new ImageView[] {image1Card, image2Card, image3Card, image4Card};
    }

    /**
     * Returns the label displaying the current table sum.
     *
     * @return label showing the table sum.
     */
    public Label getLabelSum() {
        return labelSum;
    }

    /**
     * Returns the label displaying the current player's turn.
     *
     * @return label showing the current turn.
     */
    public Label getLabelTurn() {
        return labelTurn;
    }

    /**
     * Returns the containers displaying the bot player statuses.
     *
     * @return array containing the three bot status containers.
     */
    public Node[] getBotStatusBoxes() {
        return new Node[] {boxBot1Status, boxBot2Status, boxBot3Status};}

    /**
     * Returns the image views displaying the bot players' cards.
     *
     * @return array containing the three bot card image views.
     */
    public ImageView[] getBotCards() {
        return new ImageView[] {cardBot1, cardBot2, cardBot3};
    }
}