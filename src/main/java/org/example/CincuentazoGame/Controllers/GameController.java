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


public class GameController {
    @FXML private VBox boxBot1Status;
    @FXML private VBox boxBot2Status;
    @FXML private VBox boxBot3Status;

    @FXML private Button button1Card;
    @FXML private Button button2Card;
    @FXML private Button button3Card;
    @FXML private Button button4Card;
    @FXML private Button buttonDeck;

    @FXML private ImageView cardBot1;
    @FXML private ImageView cardBot2;
    @FXML private ImageView cardBot3;

    @FXML private ImageView image1Card;
    @FXML private ImageView image2Card;
    @FXML private ImageView image3Card;
    @FXML private ImageView image4Card;
    @FXML private ImageView imageLastCard;

    @FXML private Button exitButton;
    @FXML private Button helpButtom;

    @FXML private Label labelSum;
    @FXML private Label labelTurn;

    @FXML private TextField numberCardsDeck;
    @FXML private TextField selectedCardField;

    @FXML private Button playCardButton;


    private Game game;
    private Card selectedCard;
    private Random random = new Random();
    private boolean cardPlayed = false;
    private GameView gameView;
    private final AlertBox alertBox = new AlertBox();

    private BotTurnThread botTurnThread;
    private GameTimerThread timerThread;
    private PauseTransition finishGameDelay;
    private boolean exiting;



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

    //Connect Controller to the view to avoid creating another window
    public void setGameView(GameView gameView) {
        this.gameView = gameView;
    }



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

    private Button[] getCardButtons() {
        return new Button[] {button1Card, button2Card, button3Card, button4Card};
    }

    private void highlightSelectedCard(int cardIndex) {
        clearSelectedHighlight();
        getCardButtons()[cardIndex].getStyleClass().add("selected-card");
    }

    private void clearSelectedHighlight() {
        for (Button button : getCardButtons()) {
            button.getStyleClass().remove("selected-card");
        }
    }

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



    private void startNextTurn() {
        //Avoid a continuing when the game has finished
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

    private int getRandomDelay() {
        return 2000 + random.nextInt(2001);
    }


    //Second thread: counts the seconds of the game
    private void startTimer() {
        stopTimer();
        timerThread = new GameTimerThread(seconds -> gameView.updateTimer(seconds));
        timerThread.start();
    }

    private void stopTimer() {
        if (timerThread != null) {
            timerThread.cancel();
            timerThread = null;
        }
    }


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

            //marked exception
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


    public void exitGame() {
        if (exiting) {
            return;
        }
        exiting = true;
        stopBotTurn();

        gameView.exitGame();
    }


    public void instructions() {
        alertBox.showInstructions();
    }





    //Getters of the elements (avoid another constructor in GameView)
    public ImageView getImageLastCard() {
        return imageLastCard;
    }
    public ImageView[] getCardImages() {
        return new ImageView[] {image1Card, image2Card, image3Card, image4Card};
    }
    public Label getLabelSum() {
        return labelSum;
    }
    public Label getLabelTurn() {
        return labelTurn;
    }
    public Node[] getBotStatusBoxes() {
        return new Node[] {boxBot1Status, boxBot2Status, boxBot3Status};}
    public ImageView[] getBotCards() {
        return new ImageView[] {cardBot1, cardBot2, cardBot3};
    }
}