package org.example.CincuentazoGame.Views;

import javafx.scene.image.Image;
import org.example.CincuentazoGame.Models.Card;

import java.io.InputStream;




public class CardImage {

    private static final String imagePath = "/org/images/cards/";

    public static Image getCardImage(Card card) {
        String imageName = card.getLetterNumber() + card.getSuit() + ".png";

        String resourcePath = imagePath + imageName;


        try {
            InputStream inputStream = CardImage.class.getResourceAsStream(resourcePath);

            if (inputStream == null) {
                throw new IllegalArgumentException("Image not found: " + resourcePath);
            }
            return new Image(inputStream);


        } catch (IllegalArgumentException exception) {
            throw exception;

        } catch (Exception exception) {
            throw new RuntimeException("Error loading image: " + resourcePath, exception);
        }
    }
}