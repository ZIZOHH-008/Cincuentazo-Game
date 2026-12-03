package org.example.CincuentazoGame.Models;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.*;

class GameFlowTest {

    private Game game;
    private Player human;
    private Player bot;

    @BeforeEach
    void setUp() {
        game = new Game();
        human = new Player("Human");
        bot = new Player("Bot 1", 0);
        game.addPlayer(human);
        game.addPlayer(bot);
        game.setHumanPlayer(human);
    }

    private Card card(int value, String name, char suit) {
        return new Card(value, name, suit);
    }

    private void giveCards(Player player, Card... cards) {
        for (Card c : cards) {
            player.addCard(c);
        }
    }

    @Test
    void playerWithoutPlayableCardsIsEliminatedAndCardsGoToTheDeck() {
        game.tableSum = 48;
        giveCards(human, card(5, "5", 'H'), card(6, "6", 'H'),
                card(7, "7", 'H'), card(8, "8", 'H'));

        boolean eliminated = game.checkPlayerElimination(human);

        assertTrue(eliminated);
        assertEquals(1, game.getPlayers().size());
        assertEquals(0, human.getHand().getSize());
        assertEquals(56, game.getRemainCards()); // 52 + the 4 returned cards
    }

    @Test
    void playerWithAPlayableCardIsNotEliminated() {
        game.tableSum = 48;
        giveCards(human, card(8, "8", 'H'), card(7, "7", 'H'),
                card(6, "6", 'H'), card(2, "2", 'H')); // the 2 still fits

        assertFalse(game.checkPlayerElimination(human));
        assertEquals(2, game.getPlayers().size());
        assertEquals(4, human.getHand().getSize());
    }

    @Test
    void aceCanStillBePlayedAsOneWhenSumIs49() {
        game.tableSum = 49;
        giveCards(human, card(11, "A", 'S'));

        assertFalse(game.checkPlayerElimination(human));
    }

    @Test
    void aceCannotBePlayedWhenSumIsFifty() {
        game.tableSum = 50;
        giveCards(human, card(11, "A", 'S'));

        assertTrue(game.checkPlayerElimination(human));
    }

    @Test
    void thereIsNoWinnerWhileSeveralPlayersRemain() {
        assertNull(game.detWinner());
        assertTrue(game.isRoundActive());
    }

    @Test
    void lastRemainingPlayerIsTheWinner() {
        game.tableSum = 50;
        giveCards(human, card(5, "5", 'H'));

        assertTrue(game.checkPlayerElimination(human));

        assertSame(bot, game.detWinner());
        assertFalse(game.isRoundActive());
    }

    @Test
    void advanceTurnCyclesThroughThePlayers() {
        assertSame(human, game.getCurrentPlayer());

        game.advanceTurn();
        assertSame(bot, game.getCurrentPlayer());

        game.advanceTurn();
        assertSame(human, game.getCurrentPlayer());
    }

    @Test
    void drawCardFillsTheHandUpToFourAndNoMore() {
        giveCards(human, card(2, "2", 'H'), card(3, "3", 'H'), card(4, "4", 'H'));

        assertTrue(game.drawCard(human));
        assertEquals(4, human.getHand().getSize());
        assertEquals(51, game.getRemainCards());

        assertFalse(game.drawCard(human)); // hand already full
        assertEquals(51, game.getRemainCards());
    }

    @Test
    void emptyDeckIsRebuiltFromTableCardsExceptTheLastOne() {
        game.dealInitialCards();
        game.tableSum = 0; // the initial card is random, so we fix the sum

        ArrayList<Card> played = new ArrayList<>();
        for (int i = 0; i < 4; i++) {
            played.add(human.getHand().getCard(i));
        }
        for (Card c : played) {
            assertTrue(game.playCard(human, c, 1));
        }
        Card lastPlayed = played.get(3);

        // Empty the deck: draw a card and throw it away until none remain
        while (game.getRemainCards() > 0) {
            game.drawCard(human);
            human.getHand().removeAllCards();
        }
        assertEquals(0, game.getRemainCards());
        int sumBefore = game.getTableSum();

        assertTrue(game.drawCard(human));

        // Table had 5 cards (initial + 4 played): 4 go back to the deck, 1 is drawn
        assertEquals(3, game.getRemainCards());
        assertEquals(1, human.getHand().getSize());
        assertSame(lastPlayed, game.getTableCard());
        assertEquals(sumBefore, game.getTableSum());
    }
}