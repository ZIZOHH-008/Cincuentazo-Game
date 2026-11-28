package org.example.CincuentazoGame.Models;

import java.util.ArrayList;



public class Game implements IGameLog{
    private boolean StatusRound = true;

    private ArrayList<Player> players;
    private Deck deck;
    private Card tableCard;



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
    }


    public Card getTableCard() {
        return tableCard;
    }

    public Player getHumanPlayer() {
        return players.get(0); //Always the first player in the vector
    }



    public void detWinner(){}

    public void rebootHands(){}


    public void startRound(){}

    public void endRound(){}
}
