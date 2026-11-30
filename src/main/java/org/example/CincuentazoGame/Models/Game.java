package org.example.CincuentazoGame.Models;

import java.util.ArrayList;



public class Game implements IGameLog{
    private boolean StatusRound = true;

    private ArrayList<Player> players;
    private Deck deck;
    private Card tableCard;
    private int tableSum;



    public Game() {
        players = new ArrayList<>();
        deck = new Deck();
    }


    public ArrayList<Player> getPlayers() {
        return players;
    }

    public void addPlayer(Player player) {
        players.add(player);
    }



    public void dealInitialCards() {
        for (Player player : players) { //Cards for players
            for (int i = 0; i < 4; i++) {
                player.addCard(deck.dealCard());
            }
        }
        logEvent("Cards added to players' hand, and First card on table");
        tableCard = deck.dealCard(); //Initial card in the table
        tableSum = getFixedCardValue(tableCard);
    }

    private int getFixedCardValue(Card card) {
        String letter = card.getLetterNumber();

        if (letter.equals("A")) {
            return 1;
        }

        if (letter.equals("9")) {
            return 0;
        }

        if (letter.equals("J") || letter.equals("Q") || letter.equals("K")) {
            return -10;
        }

        return card.getValue();
    }

    private int getPlayedCardValue(Card card, int currentSum) {
        String letter = card.getLetterNumber();

        if (letter.equals("A")) {
            if (currentSum + 10 <= 50) {
                return 10;
            }

            return 1;
        }

        return getFixedCardValue(card);
    }

    public boolean canPlayCard(Card card) {
        String letter = card.getLetterNumber();

        if (letter.equals("A")) {
            return (tableSum + 10 <= 50) || (tableSum + 1 <= 50);
        }

        int cardValue = getFixedCardValue(card);

        return tableSum + cardValue <= 50;
    }


    public Card getTableCard() {
        return tableCard;
    }

    public int getTableSum() {
        return tableSum;
    }

    public Player getHumanPlayer() {
        return players.get(0); //Always the first player in the vector
    }



    public void detWinner(){}

    public void rebootHands(){}


    public void startRound(){}

    public void endRound(){}
}
