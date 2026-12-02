package org.example.CincuentazoGame.Models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameRulesTest {

    private Game game;
    private Player human;

    @BeforeEach
    void setUp() {
        game = new Game();
        human = new Player("Human");
        game.addPlayer(human);
        game.setHumanPlayer(human);
    }

    @Test
    void numberCardsAddTheirFaceValue() {
        assertEquals(2, game.getCardValue(new Card(2, "2", 'H'), 0));
        assertEquals(8, game.getCardValue(new Card(8, "8", 'S'), 0));
        assertEquals(10, game.getCardValue(new Card(10, "10", 'D'), 0));
    }

    @Test
    void nineNeitherAddsNorSubtracts() {
        assertEquals(0, game.getCardValue(new Card(9, "9", 'C'), 0));
    }

    @Test
    void figuresSubtractTen() {
        assertEquals(-10, game.getCardValue(new Card(10, "J", 'H'), 0));
        assertEquals(-10, game.getCardValue(new Card(10, "Q", 'H'), 0));
        assertEquals(-10, game.getCardValue(new Card(10, "K", 'H'), 0));
    }

    @Test
    void aceTakesTheValueChosen() {
        Card ace = new Card(11, "A", 'S');
        assertEquals(1, game.getCardValue(ace, 1));
        assertEquals(10, game.getCardValue(ace, 10));
    }

    @Test
    void cannotPlayCardThatExceedsFifty() {
        Card card = new Card(8, "8", 'H');
        human.addCard(card);
        game.tableSum = 45;

        assertFalse(game.playCard(human, card, 0));
        assertEquals(45, game.getTableSum());
        assertTrue(human.getHand().containsCard(card));
    }

    @Test
    void canReachExactlyFifty() {
        Card card = new Card(5, "5", 'D');
        human.addCard(card);
        game.tableSum = 45;

        assertTrue(game.playCard(human, card, 0));
        assertEquals(50, game.getTableSum());
    }

    @Test
    void playingValidCardUpdatesSumHandAndTableCard() {
        Card card = new Card(5, "5", 'C');
        human.addCard(card);
        game.tableSum = 20;

        assertTrue(game.playCard(human, card, 0));
        assertEquals(25, game.getTableSum());
        assertFalse(human.getHand().containsCard(card));
        assertSame(card, game.getTableCard());
    }

    @Test
    void figureReducesTheTableSum() {
        Card king = new Card(10, "K", 'S');
        human.addCard(king);
        game.tableSum = 30;

        assertTrue(game.playCard(human, king, 0));
        assertEquals(20, game.getTableSum());
    }
}