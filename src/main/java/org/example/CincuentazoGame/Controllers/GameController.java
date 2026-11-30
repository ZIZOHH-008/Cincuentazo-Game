package org.example.CincuentazoGame.Controllers;

import javafx.animation.PauseTransition;
import javafx.fxml.FXML;
import javafx.scene.Node;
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
import org.example.CincuentazoGame.Views.GameView;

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
    private GameView gameView;



    @FXML
    private void initialize() {
        button1Card.setOnAction(event -> selectCard(0));
        button2Card.setOnAction(event -> selectCard(1));
        button3Card.setOnAction(event -> selectCard(2));
        button4Card.setOnAction(event -> selectCard(3));

        playCardButton.setOnAction(event -> playSelectedCard());
        buttonDeck.setOnAction(event -> takeCard());


        //GameView instance save references to components (show it and that methods)
        gameView = new GameView(
                imageLastCard,
                new ImageView[] {image1Card, image2Card, image3Card, image4Card},
                labelSum, labelTurn,
                new Node[]{ boxBot1Status,boxBot2Status,boxBot3Status}, //show it or deleted (depend of the players)
                new ImageView[]{cardBot1,cardBot2,cardBot3}
        );
    }

    public void setGame(Game game) {
        this.game = game;

        game.dealInitialCards();
        gameView.updateTurnLabel(game);
        gameView.updateGameView(game);
        gameView.updateBotVisibility(game.getPlayers().size());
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

        gameView.updateGameView(game);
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
        gameView.updateGameView(game);
        game.advanceTurn();
        gameView.updateTurnLabel(game);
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

        gameView.hideBotCard(botIndex);
        gameView.updateTable(game);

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

            gameView.showBotCard(botIndex);
            game.advanceTurn();
            gameView.updateTurnLabel(game);
            startNextTurn();
        });

        delay.play();
    }

    private double getRandomDelay() {
        return 2000 + random.nextInt(2001);
    }
}