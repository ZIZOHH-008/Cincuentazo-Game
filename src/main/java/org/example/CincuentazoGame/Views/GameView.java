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



public class GameView extends Stage {
    private GameController controller;

    private ImageView imageLastCard;
    private ImageView[] cardImages;
    private Label labelSum;
    private Label labelTurn;
    private Node[] botStatusBoxes;
    private ImageView[] botCards;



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

    public void startNewGame(Game game) {
        controller.setGame(game);
    }




    public void updateGameView(Game game) {
        updatePlayerCards(game.getHumanPlayer().getHand());
        updateTable(game);
        updateTurnLabel(game);
    }


    public void updateTable(Game game) {
        imageLastCard.setImage(
                CardImage.getCardImage(game.getTableCard())
        );

        labelSum.setText(
                String.valueOf(game.getTableSum())
        );
    }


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


    public void updateTurnLabel(Game game) {
        Player currentPlayer = game.getCurrentPlayer();

        if (currentPlayer == game.getHumanPlayer()) {
            labelTurn.setText("You");
            return;
        }

        int botNumber = currentPlayer.getBotViewIndex() + 1;

        labelTurn.setText("Bot " + botNumber);
    }


    public void updateBotVisibility(int playerCount) {

        for (int i = 0; i < botStatusBoxes.length; i++) {
            boolean visible = playerCount >= i + 2;

            botStatusBoxes[i].setVisible(visible);
            botStatusBoxes[i].setManaged(visible);
        }
    }


    public void updateDeckCounter(Game game, TextField numberCardsDeck) {
        numberCardsDeck.setText(String.valueOf(game.getRemainCards()));
    }



    public void hideBotCard(int botIndex) {
        botCards[botIndex].setVisible(false);
        botCards[botIndex].setManaged(false);
    }


    public void showBotCard(int botIndex) {
        botCards[botIndex].setVisible(true);
        botCards[botIndex].setManaged(true);
    }


    public void hideBotPlayer(int botIndex) {
        if (botIndex < 0 || botIndex >= botCards.length) {
            return;
        }

        botCards[botIndex].setVisible(false);
        botCards[botIndex].setManaged(false);

        botStatusBoxes[botIndex].setVisible(false);
        botStatusBoxes[botIndex].setManaged(false);
    }

    public void hideHumanCards() {
        for (ImageView cardImage : cardImages) {
            cardImage.setImage(null);
            cardImage.setVisible(false);
            cardImage.setManaged(false);
        }
    }

    public void updateTimer(int seconds) {
        setTitle(String.format("Cincuentazo - %02d:%02d", seconds / 60, seconds % 60));
    }


    public void exitGame() {
        try {
            new WelcomeView().start(new Stage());
            close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}