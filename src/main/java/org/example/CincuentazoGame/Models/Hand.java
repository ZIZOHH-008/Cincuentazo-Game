package org.example.CincuentazoGame.Models;

import java.util.ArrayList;



public class Hand implements IGameLog {
    private ArrayList<Card> Cards;
    private static final int maxSize = 4;


    public Hand() {
        Cards = new ArrayList<>();
    }


    public void addCard(Card card) {
        if (Cards.size() < maxSize) {
            Cards.add(card);
        }
        else{
            logEvent("Error - Can not take cards");
        }
    }



    //Consult Card on Hand
    public Card getCard(int index) {
        return Cards.get(index);
    }



    //When player plays
    public boolean removeCard(Card card) {
        return Cards.remove(card);
    }



    //To have more decks if there are few cards
    public int getSize() {
        return Cards.size();
    }



    //Verify if exist THAT card in the Hand
    public boolean containsCard(Card card) {
        return Cards.contains(card);
    }


    public boolean isFull() {
        return Cards.size() == maxSize;
    }


    public ArrayList<Card> removeAllCards() {
        ArrayList<Card> removedCards = new ArrayList<>(Cards);
        Cards.clear();

        return removedCards;
    }
}