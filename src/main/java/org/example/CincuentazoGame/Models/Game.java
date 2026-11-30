package org.example.CincuentazoGame.Models;

import java.util.ArrayList;



public class Game implements IGameLog{
    private boolean StatusRound = true;

    private ArrayList<Player> players;
    private Deck deck;
    private Card tableCard;
    private int currentPlayerIndex = 0; //0 is always human player
    public int tableSum = 0;
    private ArrayList<Card> tableCards = new ArrayList<>(); //To save the cards that have been played




    public Game() {
        players = new ArrayList<>();
        deck = new Deck();
    }


    public boolean playCard(Player player, Card card, int aceValue) {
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


        //To see on the console
        Player currentPlayer = getCurrentPlayer();
        if (currentPlayer == getHumanPlayer()) {
            logEvent("Human played " + card.getLetterNumber());
        } else {
            int botNumber = getPlayers().indexOf(currentPlayer);
            logEvent("Bot " + (botNumber) + " played " + card.getLetterNumber());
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

    public Player getHumanPlayer() {
        return players.get(0); //Always the first player in the vector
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
        tableSum = getCardValue(tableCard, 11);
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

        //Recycle cards
        if (deck.remainCards() == 0) {
            recycleTableCards();
        }
        Card card = deck.dealCard();

        if (card == null) {
            return false;
        }


        player.addCard(card);

        Player currentPlayer = getCurrentPlayer();
        if (currentPlayer == getHumanPlayer()) {
            logEvent("Human drew a card ");
        } else {
            int botNumber = getPlayers().indexOf(currentPlayer);
            logEvent("Bot " + (botNumber) + " drew a card");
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




    //============== For Final (I think, I'm not sure)==============
    public void detWinner(){}

    public void rebootHands(){}


    public void startRound(){}

    public void endRound(){}
}
