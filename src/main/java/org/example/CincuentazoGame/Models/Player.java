package org.example.CincuentazoGame.Models;


public class Player implements IGameLog {
    private String name;
    private boolean resultRound;
    private Hand hand;


    public Player(String name){
        this.name = name;
        this.hand = new Hand();
    }

    public String getName() {
        return name;
    }

    public void takeTurn(){}

    public boolean getResultRound(){
        return resultRound;
    }


    public void addCard(Card card) {
        hand.addCard(card);
    }

    //Consult hand
    public Hand getHand() {
        return hand;
    }




}
