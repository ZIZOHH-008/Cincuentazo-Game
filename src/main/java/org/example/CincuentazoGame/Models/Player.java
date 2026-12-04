package org.example.CincuentazoGame.Models;


/**
 * Represents a player in the game, managing their identity, hand, and bot view position.
 */
public class Player implements IGameLog {

    /**
     * Stores the player's name.
     */
    private String name;

    /**
     * Indicates the player's round result.
     */
    private boolean resultRound;

    /**
     * Stores the cards held by the player.
     */
    private Hand hand;

    /**
     * Stores the index used to identify the bot's position in the game interface.
     */
    private int botViewIndex;

    /**
     * Creates a human player with an empty hand.
     *
     * @param name the player's name.
     */
    // Human
    public Player(String name) {
        this.name = name;
        this.hand = new Hand();
        this.botViewIndex = -1;
    }

    /**
     * Creates a bot player with an empty hand and a specified view position.
     *
     * @param name the player's name.
     * @param botViewIndex the bot's position index in the game interface.
     */
    // Bot
    public Player(String name, int botViewIndex) {
        this.name = name;
        this.hand = new Hand();
        this.botViewIndex = botViewIndex;
    }

    /**
     * Returns the bot's view position index.
     *
     * @return the bot's view position index.
     */
    public int getBotViewIndex() {
        return botViewIndex;
    }

    /**
     * Adds a card to the player's hand.
     *
     * @param card the card to be added.
     */
    public void addCard(Card card) {
        hand.addCard(card);
    }

    /**
     * Returns the player's hand.
     *
     * @return the player's hand.
     */
    public Hand getHand() {
        return hand;
    }

    /**
     * Returns the player's name.
     *
     * @return the player's name.
     */
    public String getName() {
        return name;
    }
}