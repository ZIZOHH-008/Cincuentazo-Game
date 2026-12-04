package org.example.CincuentazoGame.Models;

import java.util.ArrayList;
import java.util.Collections;

/**
 * Represents the deck of cards used throughout the game.
 * It manages card creation, shuffling, dealing, and recycling.
 */
public class Deck implements IGameLog {

    /**
     * Stores the cards currently available in the deck.
     */
    private ArrayList<Card> Cards;

    /**
     * Creates and initializes a deck of cards with four suits.
     * The cards are shuffled after creation.
     */
    public Deck(){
        Cards = new ArrayList<>();
        char suits[] = {'H','D','S','C'};

        for(int deck = 0; deck<1; deck++){   // Changing the deck comparator increases the number of decks.
            for(int i = 0; i < 4; i++){

                Cards.add(new Card(11,"A",suits[i])); //A

                for(int j = 2; j <= 10; j++){
                    Cards.add(new Card(j, String.valueOf(j), suits[i]));    //All Cards
                }

                //JQK Cards
                Cards.add(new Card(10,"J",suits[i]));
                Cards.add(new Card(10,"Q",suits[i]));
                Cards.add(new Card(10,"K",suits[i]));
            }
        }
        Shuffle();
        logEvent("Deck created");
    };

    /**
     * Randomly rearranges the cards in the deck.
     */
    public void Shuffle(){
        Collections.shuffle(Cards);
    }

    /**
     * Removes and returns the first available card from the deck.
     *
     * @return the card removed from the deck.
     * @throws DeckException if the deck is empty.
     */
    //Gets position 0, deletes it, and returns it
    public Card dealCard() {
        if (Cards.isEmpty()) {
            throw new DeckException("Cannot deal a card: the deck is empty.");
        }
        return Cards.remove(0);
    }

    /**
     * Returns the number of cards remaining in the deck.
     *
     * @return the number of available cards.
     */
    public int remainCards(){
        return Cards.size();
    }

    /**
     * Adds previously played cards back into the deck and shuffles them.
     *
     * @param recycledCards the cards to be returned to the deck.
     */
    public void recycleCards(ArrayList<Card> recycledCards) {
        Cards.addAll(recycledCards);
        Shuffle();

        logEvent("Cards recycled into deck");
    }

    /**
     * Adds a collection of cards to the deck without shuffling it.
     *
     * @param cards the cards to be added.
     */
    public void addCardsDeck(ArrayList<Card> cards) {
        Cards.addAll(cards);
    }
}
