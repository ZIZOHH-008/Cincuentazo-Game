package org.example.CincuentazoGame.Controllers;

import javafx.animation.PauseTransition;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.util.Duration;
import org.example.CincuentazoGame.Models.Card;
import org.example.CincuentazoGame.Models.Game;
import org.example.CincuentazoGame.Models.Hand;
import org.example.CincuentazoGame.Models.Player;
import org.example.CincuentazoGame.Views.CardImage;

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
    @FXML private ImageView imageDeck; //I think we're never going to use this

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



    // THIS MUST BE IN GAMEVIEW (I think)
    private void updateGameView() {
        updatePlayerCards();
        updateTable();
        updateTurnLabel();
    }
    private void updateTable() {
        imageLastCard.setImage(
                CardImage.getCardImage(game.getTableCard())
        );
        labelSum.setText(String.valueOf(game.getTableSum()));
    }
    private void updatePlayerCards() {
        Hand hand = game.getHumanPlayer().getHand();
        ImageView[] cardImages = {
                image1Card,
                image2Card,
                image3Card,
                image4Card
        };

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
    private void updateTurnLabel() {
        Player currentPlayer = game.getCurrentPlayer();

        if (currentPlayer == game.getHumanPlayer()) {
            labelTurn.setText("You");
            return;
        }

        int botNumber = game.getPlayers().indexOf(currentPlayer);

        labelTurn.setText("Bot " + botNumber);
    }

    private void updateBotVisibility() {
        int playerCount = game.getPlayers().size();

        boxBot1Status.setVisible(playerCount >= 2);
        boxBot1Status.setManaged(playerCount >= 2);

        boxBot2Status.setVisible(playerCount >= 3);
        boxBot2Status.setManaged(playerCount >= 3);

        boxBot3Status.setVisible(playerCount >= 4);
        boxBot3Status.setManaged(playerCount >= 4);
    }
    private void hideBotCard(int botIndex) {
        ImageView[] botCards = {
                cardBot1,
                cardBot2,
                cardBot3
        };

        botCards[botIndex].setVisible(false);
        botCards[botIndex].setManaged(false);
    }
    private void showBotCard(int botIndex) {
        ImageView[] botCards = {
                cardBot1,
                cardBot2,
                cardBot3
        };

        botCards[botIndex].setVisible(true);
        botCards[botIndex].setManaged(true);
    }




    @FXML
    private void initialize() {
        button1Card.setOnAction(event -> selectCard(0));
        button2Card.setOnAction(event -> selectCard(1));
        button3Card.setOnAction(event -> selectCard(2));
        button4Card.setOnAction(event -> selectCard(3));

        playCardButton.setOnAction(event -> playSelectedCard());
        buttonDeck.setOnAction(event -> takeCard());
    }

    public void setGame(Game game) {
        this.game = game;

        game.dealInitialCards();
        updateTurnLabel();
        updateGameView();
        updateBotVisibility();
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

        selectedCard = hand.getCard(cardIndex);
        int cardValue = game.getCardValue(selectedCard, 1);
        selectedCardField.setText(String.valueOf(cardValue));
    }

    private void playSelectedCard() {
        if (game == null || selectedCard == null || cardPlayed) {
            return;
        }

        Player player = game.getCurrentPlayer();

        boolean played = game.playCard(player, selectedCard, 1);

        if (!played) {
            return;
        }

        cardPlayed = true;

        selectedCard = null;
        selectedCardField.clear();

        updateGameView();
    }



    private void startNextTurn() {
        Player currentPlayer = game.getCurrentPlayer();

        if (currentPlayer == game.getHumanPlayer()) {  //if players is a human, finish this method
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

        cardPlayed = false;
        updateGameView();
        game.advanceTurn();
        updateTurnLabel();
        startNextTurn();
    }



    private void startBotTurn() {
        Player currentPlayer = game.getCurrentPlayer();

        if (currentPlayer == game.getHumanPlayer()) {
            return;
        }

        int botIndex = game.getPlayers().indexOf(currentPlayer) - 1;

        PauseTransition delay = new PauseTransition(
                Duration.millis(getRandomDelay())
        );

        delay.setOnFinished(event -> playBotCard(botIndex));
        delay.play();
    }

    private void playBotCard(int botIndex) {
        Player bot = game.getCurrentPlayer();

        ArrayList<Card> playableCards = game.getPlayableCards(bot);

        if (playableCards.isEmpty()) {
            // A1, this fuction for later, deleted users
            return;
        }

        int cardIndex = random.nextInt(playableCards.size());
        Card selectedCard = playableCards.get(cardIndex);

        int aceValue = 1;

        if (selectedCard.getLetterNumber().equals("A")) {
            aceValue = 1;
        }

        boolean played = game.playCard(bot, selectedCard, aceValue);

        if (!played) {
            return;
        }

        hideBotCard(botIndex);
        updateTable();

        takeBotCard(botIndex);
    }

    private void takeBotCard(int botIndex) {
        PauseTransition delay = new PauseTransition(
                Duration.millis(getRandomDelay())
        );

        delay.setOnFinished(event -> {
            Player bot = game.getCurrentPlayer();

            boolean drawn = game.drawCard(bot);

            if (!drawn) {
                return;
            }

            showBotCard(botIndex);
            game.advanceTurn();
            updateTurnLabel();
            startNextTurn();
        });

        delay.play();
    }

    private double getRandomDelay() {
        return 2000 + random.nextInt(2001);
    }
}
