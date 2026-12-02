package org.example.CincuentazoGame.Models;

import java.util.ArrayList;



public class Game implements IGameLog {
    private boolean StatusRound = true;

    private ArrayList<Player> players;
    private Deck deck;
    private Card tableCard;
    private int currentPlayerIndex = 0; //0 is always human player
    public int tableSum = 0;
    private ArrayList<Card> tableCards = new ArrayList<>(); //To save the cards that have been played
    private Player humanPlayer;
    private boolean gameFinished = false;


    public Game() {
        players = new ArrayList<>();
        deck = new Deck();
    }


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

        Player currentPlayer = getCurrentPlayer();

        if (currentPlayer == getHumanPlayer()) {
            logEvent("Human played " + card.getLetterNumber());
        } else {
            int botNumber = getPlayers().indexOf(currentPlayer);
            logEvent("Bot " + botNumber + " played " + card.getLetterNumber());
        }

        return true;
    }


    //============== About players ==============
    public ArrayList<Player> getPlayers() {
        return players;
    }

    public void addPlayer(Player player) {
        players.add(player);
    }


    public void setHumanPlayer(Player player) {
        humanPlayer = player;
    }


    public Player getHumanPlayer() {
        return humanPlayer;
    }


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


    public Player getCurrentPlayer() {
        return players.get(currentPlayerIndex);
    }

    public void advanceTurn() {
        currentPlayerIndex++;

        if (currentPlayerIndex >= players.size()) {
            currentPlayerIndex = 0;
        }
    }





    //============== About cards and Game state ==============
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

    public int getAceValue() {
        if (tableSum + 10 > 50) {
            return 1;
        }
        return 10;
    }


    //Returns only the cards that have conditions to play
    public ArrayList<Card> getPlayableCards(Player player) {
        ArrayList<Card> playableCards = new ArrayList<>();

        Hand hand = player.getHand();

        for (int i = 0; i < hand.getSize(); i++) {
            Card card = hand.getCard(i);

            if (isPlayableCard(card)) {
                playableCards.add(card);
            }
        }

        return playableCards;
    }


    public boolean isPlayableCard(Card card) {
        String cardName = card.getLetterNumber();

        if (cardName.equals("A")) {
            return (tableSum + 1 <= 50 || tableSum + 10 <= 50);
        }

        int newSum = tableSum + getCardValue(card, 0);

        return newSum <= 50;
    }


    public Card getTableCard() {
        return tableCard;
    }


    public int getTableSum() {
        return tableSum;
    }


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

        Player currentPlayer = getCurrentPlayer();

        if (currentPlayer == getHumanPlayer()) {
            logEvent("Human drew a card");
        } else {
            int botNumber = getPlayers().indexOf(currentPlayer);
            logEvent("Bot " + botNumber + " drew a card");
        }

        return true;
    }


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


    public int getRemainCards() {
        return deck.remainCards();
    }

    public boolean isRoundActive() {
        return StatusRound;
    }

    public void endRound() {
        StatusRound = false;
    }


    public Player detWinner() {
        if (players.size() != 1) {
            return null;
        }
        return players.get(0);
    }


    public boolean isGameFinished() {
        return gameFinished;
    }

    public void setGameFinished(boolean gameFinished) {
        this.gameFinished = gameFinished;
    }

};
