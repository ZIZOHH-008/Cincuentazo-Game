package org.example.CincuentazoGame.Controllers;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import org.example.CincuentazoGame.Models.Game;
import org.example.CincuentazoGame.Models.Hand;
import org.example.CincuentazoGame.Views.CardImage;



public class GameController {
    @FXML private HBox boxBot1Status;
    @FXML private HBox boxBot2Status;
    @FXML private HBox boxBot3Status;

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




    public void startNewGame(){

    }



    public void setGame(Game game) {
        this.game = game;
        game.dealInitialCards();

        updateInitPlayerCards();
        updateLastCardTable();
    }



    private void updateInitPlayerCards() {
        Hand hand = game.getHumanPlayer().getHand();
        image1Card.setImage(CardImage.getCardImage(hand.getCard(0)));
        image2Card.setImage(CardImage.getCardImage(hand.getCard(1)));
        image3Card.setImage(CardImage.getCardImage(hand.getCard(2)));
        image4Card.setImage(CardImage.getCardImage(hand.getCard(3)));

    }

    private void updateLastCardTable() {
        imageLastCard.setImage(
                CardImage.getCardImage(game.getTableCard())
        );

    }
}
