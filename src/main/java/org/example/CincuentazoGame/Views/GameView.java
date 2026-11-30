package org.example.CincuentazoGame.Views;

import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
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



    //constructor to have elements of FXML
    public GameView(ImageView imageLastCard, ImageView[] cardImages, Label labelSum, Label labelTurn,
                    Node[] botStatusBoxes, ImageView[] botCards) {

                this.imageLastCard = imageLastCard;
                this.cardImages = cardImages;
                this.labelSum = labelSum;
                this.labelTurn = labelTurn;
                this.botStatusBoxes = botStatusBoxes;
                this.botCards = botCards;
            }




    public GameView() throws IOException {
        FXMLLoader loader = new FXMLLoader(
                getClass().getResource("/org/example/CincuentazoGame/GameView.fxml")
        );

        Parent root = loader.load();
        controller = loader.getController();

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

        int botNumber = game.getPlayers().indexOf(currentPlayer);

        labelTurn.setText("Bot " + botNumber);
    }


    public void updateBotVisibility(int playerCount) {

        for (int i = 0; i < botStatusBoxes.length; i++) {
            boolean visible = playerCount >= i + 2;

            botStatusBoxes[i].setVisible(visible);
            botStatusBoxes[i].setManaged(visible);
        }
    }


    public void hideBotCard(int botIndex) {
        botCards[botIndex].setVisible(false);
        botCards[botIndex].setManaged(false);
    }


    public void showBotCard(int botIndex) {
        botCards[botIndex].setVisible(true);
        botCards[botIndex].setManaged(true);
    }
}