package org.example.CincuentazoGame.Models;

/**
 * Represents a custom unchecked exception thrown when a deck operation fails.
 */
public class DeckException extends RuntimeException {

    /**
     * Creates a new deck exception with the specified error message.
     *
     * @param message the description of the error.
     */
    public DeckException(String message) {
        super(message);
    }
}