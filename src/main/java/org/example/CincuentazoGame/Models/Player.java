package org.example.CincuentazoGame.Models;


public class Player implements IGameLog {
    private String name;
    private boolean resultRound;
    private Hand hand;
    private int botViewIndex;

    //Human
    public Player(String name) {
        this.name = name;
        this.hand = new Hand();
        this.botViewIndex = -1;
    }

    //Bot
    public Player(String name, int botViewIndex) {
        this.name = name;
        this.hand = new Hand();
        this.botViewIndex = botViewIndex;
    }

    public int getBotViewIndex() {
        return botViewIndex;
    }

    public void addCard(Card card) {
        hand.addCard(card);
    }

    //Consult hand
    public Hand getHand() {
        return hand;
    }

    public String getName() {
        return name;
    }


    //for later, to determinate the winner
    public boolean getResultRound(){
        return resultRound;
    }

}
