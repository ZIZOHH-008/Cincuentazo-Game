package org.example.CincuentazoGame.Views;

import javafx.scene.image.Image;
import org.example.CincuentazoGame.Models.Card;

import java.io.InputStream;




/**
 * Provides utility methods for loading playing card images from application resources.
 */
public class CardImage {

    /**
     * Defines the resource directory containing the card images.
     */
    private static final String imagePath = "/org/images/cards/";

    /**
     * Loads and returns the image corresponding to the specified card.
     *
     * @param card the card whose image will be loaded.
     * @return the image associated with the specified card.
     * @throws IllegalArgumentException if the image resource cannot be found.
     * @throws RuntimeException if an error occurs while loading the image.
     */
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