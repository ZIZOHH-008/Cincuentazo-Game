package org.example.CincuentazoGame.Models;

import java.util.ArrayList;



/**
 * Represents a player's hand, managing the cards available during the game.
 * Each hand can contain a maximum of four cards.
 */
public class Hand implements IGameLog {

    /**
     * Stores the cards currently held by the player.
     */
    private ArrayList<Card> Cards;

    /**
     * Defines the maximum number of cards allowed in a hand.
     */
    private static final int maxSize = 4;

    /**
     * Creates an empty hand.
     */
    public Hand() {
        Cards = new ArrayList<>();
    }

    /**
     * Adds a card to the hand if it has not reached its maximum capacity.
     *
     * @param card the card to be added.
     */
    public void addCard(Card card) {
        if (Cards.size() < maxSize) {
            Cards.add(card);
        }
        else{
            logEvent("Error - Can not take cards");
        }
    }

    /**
     * Retrieves a card from the hand at the specified position.
     *
     * @param index the position of the card in the hand.
     * @return the card at the specified position.
     */
    public Card getCard(int index) {
        return Cards.get(index);
    }

    /**
     * Removes the specified card from the hand.
     *
     * @param card the card to be removed.
     * @return true if the card was successfully removed; false otherwise.
     */
    public boolean removeCard(Card card) {
        return Cards.remove(card);
    }

    /**
     * Returns the number of cards currently held in the hand.
     *
     * @return the current number of cards.
     */
    public int getSize() {
        return Cards.size();
    }

    /**
     * Checks whether the specified card is present in the hand.
     *
     * @param card the card to search for.
     * @return true if the hand contains the card; false otherwise.
     */
    public boolean containsCard(Card card) {
        return Cards.contains(card);
    }

    /**
     * Checks whether the hand has reached its maximum capacity.
     *
     * @return true if the hand contains the maximum number of cards; false otherwise.
     */
    public boolean isFull() {
        return Cards.size() == maxSize;
    }

    /**
     * Removes all cards from the hand and returns them as a list.
     *
     * @return a list containing all the cards removed from the hand.
     */
    public ArrayList<Card> removeAllCards() {
        ArrayList<Card> removedCards = new ArrayList<>(Cards);
        Cards.clear();

        return removedCards;
    }
}