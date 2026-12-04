package org.example.CincuentazoGame.Models;

import java.util.ArrayList;



/**
 * Represents the game state and manages the players, deck, and cards on the table.
 */
public class Game implements IGameLog {

    /** Indicates whether the current round is active. */
    private boolean StatusRound = true;

    /** List of players participating in the game. */
    private ArrayList<Player> players;

    /** Deck of cards used during the game. */
    private Deck deck;

    /** Last card played on the table. */
    private Card tableCard;

    /** Index of the player whose turn is currently active. */
    private int currentPlayerIndex = 0; // 0 is always human player

    /** Current sum of the values of the cards played on the table. */
    public int tableSum = 0;

    /** List of cards played on the table, used to manage card recycling. */
    private ArrayList<Card> tableCards = new ArrayList<>(); //To save the cards that have been played

    /** Reference to the human player. */
    private Player humanPlayer;

    /** Indicates whether the game has finished. */
    private boolean gameFinished = false;

    /**
     * Creates a new game and initializes an empty player list and a new deck.
     */
    public Game() {
        players = new ArrayList<>();
        deck = new Deck();
    }


    /**
     * Attempts to play a card from the specified player's hand.
     * Validates the card, checks the Ace value when applicable, and ensures
     * that the table sum does not exceed 50.
     *
     * @param player player attempting to play the card.
     * @param card card selected by the player.
     * @param aceValue value assigned to the Ace (1 or 10).
     * @return true if the card was successfully played; false if it cannot be played.
     * @throws IllegalStateException if the game has already finished.
     */
    public boolean playCard(Player player, Card card, int aceValue) {

        if (gameFinished) {
            throw new IllegalStateException(
                    "Cannot play a card because the game has finished."
            );
        }

        if (!player.getHand().containsCard(card)) {
            return false;
        }

        if (card.getLetterNumber().equals("A")) {
            if (aceValue != 1 && aceValue != 10) {
                return false;
            }
        }

        int cardValue = getCardValue(card, aceValue);

        if (tableSum + cardValue > 50) {
            return false;
        }

        player.getHand().removeCard(card);

        tableSum += cardValue;
        tableCard = card;
        tableCards.add(card);

        logEvent(player.getName() + " played " + card.getLetterNumber());

        return true;
    }


    //============== About players ==============
    /**
     * Returns the list of players participating in the game.
     *
     * @return list of players.
     */
    public ArrayList<Player> getPlayers() {
        return players;
    }

    /**
     * Adds a player to the game.
     *
     * @param player player to be added.
     */
    public void addPlayer(Player player) {
        players.add(player);
    }

    /**
     * Sets the human player for the game.
     *
     * @param player player controlled by the user.
     */
    public void setHumanPlayer(Player player) {
        humanPlayer = player;
    }

    /**
     * Returns the human player.
     *
     * @return human player instance.
     */
    public Player getHumanPlayer() {
        return humanPlayer;
    }

    /**
     * Checks whether a player must be eliminated from the game.
     * If the player has no playable cards, their hand is returned to the deck,
     * the player is removed, and the current player index is adjusted.
     * Ends the round if one or fewer players remain.
     *
     * @param player player to be checked for elimination.
     * @return true if the player was eliminated; false otherwise.
     */
    public boolean checkPlayerElimination(Player player) {
        if (player == null || !players.contains(player)) {
            return false;
        }

        ArrayList<Card> playableCards = getPlayableCards(player);

        if (!playableCards.isEmpty()) {
            return false;
        }

        int playerIndex = players.indexOf(player);
        ArrayList<Card> removedCards = player.getHand().removeAllCards();
        deck.addCardsDeck(removedCards);
        logEvent("Player eliminated: " + player.getName());
        players.remove(player);

        // Adjust the current player index after removing one
        if (playerIndex < currentPlayerIndex) {
            currentPlayerIndex--;
        }

        if (currentPlayerIndex >= players.size()) {
            currentPlayerIndex = 0;
        }

        if (players.size() <= 1) {
            endRound();
        }

        return true;
    }

    /**
     * Returns the player whose turn is currently active.
     *
     * @return current player.
     */
    public Player getCurrentPlayer() {
        return players.get(currentPlayerIndex);
    }

    /**
     * Advances the turn to the next player.
     * Returns to the first player when the end of the player list is reached.
     */
    public void advanceTurn() {
        currentPlayerIndex++;

        if (currentPlayerIndex >= players.size()) {
            currentPlayerIndex = 0;
        }
    }





    //============== About cards and Game state ==============
    /**
     * Deals four cards to each player and places the initial card on the table.
     * Initializes the table sum using the value of the initial card.
     */
    public void dealInitialCards() {
        for (Player player : players) { //Cards for players
            for (int i = 0; i < 4; i++) {
                player.addCard(deck.dealCard());
            }
        }
        logEvent("Cards added to players' hand, and First card on table");
        tableCard = deck.dealCard(); //Initial card in the table
        tableCards.add(tableCard); //Save the initial card (to recyclyng later)
        tableSum = getCardValue(tableCard, 1);
    }

    /**
     * Returns the value of a card according to the game rules.
     * Aces use the specified value, face cards subtract 10, and nines have no effect.
     *
     * @param card card whose value is calculated.
     * @param aceValue value assigned to the Ace.
     * @return calculated value of the card.
     */
    public int getCardValue(Card card, int aceValue) {
        String cardName = card.getLetterNumber();

        if (cardName.equals("A")) {
            return aceValue;
        }

        if (cardName.equals("J") || cardName.equals("Q") || cardName.equals("K")) {
            return -10;
        }

        if (cardName.equals("9")) {
            return 0;
        }

        return card.getValue();
    }

    /**
     * Determines the value to assign to an Ace based on the current table sum.
     * Returns 1 if adding 10 would exceed 50; otherwise, returns 10.
     *
     * @return value to be assigned to the Ace (1 or 10).
     */
    public int getAceValue() {
        if (tableSum + 10 > 50) {
            return 1;
        }
        return 10;
    }

    /**
     * Returns the cards in a player's hand that can be played without exceeding 50.
     *
     * @param player player whose hand is checked.
     * @return list of playable cards.
     */
    public ArrayList<Card> getPlayableCards(Player player) {
        ArrayList<Card> playableCards = new ArrayList<>();

        Hand hand = player.getHand();

        for (int i = 0; i < hand.getSize(); i++) {
            Card card = hand.getCard(i);

            if (isPlayableCard(card)) {
                playableCards.add(card);
            }
        }

        return playableCards; //Returns only the cards that have conditions to play
    }

    /**
     * Checks whether a card can be played without making the table sum exceed 50.
     * An Ace is playable if at least one of its possible values (1 or 10) is valid.
     *
     * @param card card to be checked.
     * @return true if the card can be played; false otherwise.
     */
    public boolean isPlayableCard(Card card) {
        String cardName = card.getLetterNumber();

        if (cardName.equals("A")) {
            return (tableSum + 1 <= 50 || tableSum + 10 <= 50);
        }

        int newSum = tableSum + getCardValue(card, 0);

        return newSum <= 50;
    }

    /**
     * Returns the last card played on the table.
     *
     * @return last card played.
     */
    public Card getTableCard() {
        return tableCard;
    }

    /**
     * Returns the current sum of the cards played on the table.
     *
     * @return current table sum.
     */
    public int getTableSum() {
        return tableSum;
    }


    /**
     * Draws a card from the deck and adds it to the specified player's hand.
     * Recycles the cards on the table if the deck is empty.
     *
     * @param player player who draws the card.
     * @return true if a card was successfully drawn; false if the player's hand is full.
     */
    public boolean drawCard(Player player) {
        if (player.getHand().isFull()) {
            return false;
        }

        // Recycle cards
        if (deck.remainCards() == 0) {
            recycleTableCards();
        }

        Card card = deck.dealCard();

        player.addCard(card);

        logEvent(player.getName() + " drew a card");

        return true;
    }

    /**
     * Recycles the cards played on the table, excluding the last card played.
     * The recycled cards are added to the deck and shuffled.
     * Does nothing if there are no cards available for recycling.
     */
    private void recycleTableCards() {
        if (tableCards.size() <= 1) {
            return;
        }

        ArrayList<Card> recycledCards = new ArrayList<>(
                tableCards.subList(0, tableCards.size() - 1)
        );

        deck.recycleCards(recycledCards);

        tableCards.clear();
        tableCards.add(tableCard);
    }

    /**
     * Returns the number of cards remaining in the deck.
     *
     * @return number of remaining cards.
     */
    public int getRemainCards() {
        return deck.remainCards();
    }

    /**
     * Checks whether the current round is active.
     *
     * @return true if the round is active; false otherwise.
     */
    public boolean isRoundActive() {
        return StatusRound;
    }

    /**
     * Ends the current round by marking it as inactive.
     */
    public void endRound() {
        StatusRound = false;
    }

    /**
     * Determines the winner if only one player remains in the game.
     *
     * @return the remaining player if there is exactly one; null otherwise.
     */
    public Player detWinner() {
        if (players.size() != 1) {
            return null;
        }
        return players.get(0);
    }

    /**
     * Checks whether the game has finished.
     *
     * @return true if the game has finished; false otherwise.
     */
    public boolean isGameFinished() {
        return gameFinished;
    }

    /**
     * Sets the game completion status.
     *
     * @param gameFinished true if the game has finished; false otherwise.
     */
    public void setGameFinished(boolean gameFinished) {
        this.gameFinished = gameFinished;
    }

}