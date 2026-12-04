package org.example.CincuentazoGame.Models;

/**
 * Represents a playing card with a nominal value, rank, and suit.
 */
public class Card {

    /**
     * Stores the numerical value of the card.
     */
    private int nominalValue;

    /**
     * Stores the rank of the card, represented as a number or letter.
     */
    private String cardLetterNumber;

    /**
     * Stores the suit of the card.
     */
    private char suit;

    /**
     * Creates a card with the specified value, rank, and suit.
     *
     * @param nominalValue the numerical value assigned to the card.
     * @param cardLetterNumber the rank represented as a number or letter.
     * @param suit the suit of the card.
     */
    public Card(int nominalValue, String cardLetterNumber, char suit) {
        this.nominalValue = nominalValue;
        this.cardLetterNumber = cardLetterNumber;
        this.suit = suit;
    }

    /**
     * Returns the nominal value of the card.
     *
     * @return the card's nominal value.
     */
    public int getValue() {
        return nominalValue;
    }

    /**
     * Returns the rank of the card.
     *
     * @return the card's rank represented as a number or letter.
     */
    public String getLetterNumber() {
        return cardLetterNumber;
    }

    /**
     * Returns the suit of the card.
     *
     * @return the card's suit.
     */
    public char getSuit() {
        return suit;
    }
}





