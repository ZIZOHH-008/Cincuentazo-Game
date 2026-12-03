package org.example.CincuentazoGame.Models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class DeckTest {

    private Deck deck;

    @BeforeEach
    void setUp() {
        deck = new Deck();
    }

    @Test
    void newDeckHasFiftyTwoCards() {
        assertEquals(52, deck.remainCards());
    }

    @Test
    void dealingACardRemovesItFromTheDeck() {
        Card card = deck.dealCard();

        assertNotNull(card);
        assertEquals(51, deck.remainCards());
    }

    @Test
    void allFiftyTwoCardsAreDifferent() {
        Set<String> seen = new HashSet<>();

        for (int i = 0; i < 52; i++) {
            Card card = deck.dealCard();
            seen.add(card.getLetterNumber() + card.getSuit());
        }

        assertEquals(52, seen.size());
    }

    @Test
    void dealingFromEmptyDeckThrowsDeckException() {
        for (int i = 0; i < 52; i++) {
            deck.dealCard();
        }

        assertEquals(0, deck.remainCards());
        assertThrows(DeckException.class, () -> deck.dealCard());
    }

    @Test
    void recycledCardsReturnToTheDeck() {
        ArrayList<Card> played = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            played.add(deck.dealCard());
        }
        assertEquals(47, deck.remainCards());

        deck.recycleCards(played);

        assertEquals(52, deck.remainCards());
    }

    @Test
    void addedCardsGoToTheEndOfTheDeck() {
        Card extra = new Card(5, "5", 'H');
        ArrayList<Card> eliminatedHand = new ArrayList<>();
        eliminatedHand.add(extra);

        deck.addCardsDeck(eliminatedHand);
        assertEquals(53, deck.remainCards());

        // Draw the original 52 cards first; the added card must come last
        for (int i = 0; i < 52; i++) {
            assertNotSame(extra, deck.dealCard());
        }
        assertSame(extra, deck.dealCard());
    }
}