import cs3500.pyramidsolitaire.model.hw02.*;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static cs3500.pyramidsolitaire.model.hw02.Deck.completeDeck;
import static cs3500.pyramidsolitaire.model.hw02.Deck.isValidDeck;
import static org.junit.Assert.*;


public abstract class PyramidSolitaireModelTest {

    //    getDeck tests
    @Test
    public void getDeckNotShuffled() {
        PyramidSolitaireModel<Card> g = game();
        g.startGame(completeDeck(), false, 3, 3);
        assertTrue(isValidDeck(g.getDeck()));
    }

    @Test
    public void getDeckShuffled() {
        PyramidSolitaireModel<Card> g = game();
        g.startGame(completeDeck(), true, 3, 3);
        assertTrue(isValidDeck(g.getDeck()));
    }

    //    startGame tests
    @Test(expected = IllegalArgumentException.class)
    public void startGameNullDeck() {
        game().startGame(null, false, 3, 3);
    }

    @Test(expected = IllegalArgumentException.class)
    public void startGameEmptyDeck() {
        game().startGame(new ArrayList<>(), false, 3, 3);
    }

    @Test(expected = IllegalArgumentException.class)
    public void startGameTooSmallDeck() {
        List<Card> deck = new ArrayList<>();
        deck.add(new Card(Rank.Ace, Suit.Club));
        deck.add(new Card(Rank.Ace, Suit.Heart));
        deck.add(new Card(Rank.Ace, Suit.Spade));
        deck.add(new Card(Rank.Ace, Suit.Diamond));

        game().startGame(deck, false, 3, 3);
    }

    @Test(expected = IllegalArgumentException.class)
    public void startGameTooLargeDeck() {
        List<Card> deck = completeDeck();
        deck.add(new Card(Rank.Ace, Suit.Club));
        deck.add(new Card(Rank.Two, Suit.Heart));
        deck.add(new Card(Rank.King, Suit.Spade));
        deck.add(new Card(Rank.Jack, Suit.Diamond));

        game().startGame(deck, false, 3, 3);
    }

    @Test(expected = IllegalArgumentException.class)
    public void startGameInvalidDeck() {
        List<Card> deck = completeDeck();
        deck.removeFirst();
        deck.addFirst(new Card(Rank.Ten, Suit.Club));
        deck.removeLast();
        deck.addLast(new Card(Rank.Queen, Suit.Diamond));
        game().startGame(deck, false, 3, 3);
    }

    @Test(expected = IllegalArgumentException.class)
    public void startGameZeroNumRows() {
        game().startGame(completeDeck(), false, 0, 3);
    }

    @Test(expected = IllegalArgumentException.class)
    public void startGameNegativeNumRows() {
        game().startGame(completeDeck(), false, -2, 3);
    }

    @Test(expected = IllegalArgumentException.class)
    public void startGameTooLargeNumRows() {
//        10 rows => 55 cards which is greater than total number of cards in standard deck (52 card)
        game().startGame(completeDeck(), false, 10, 1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void startGameZeroNumDraw() {
        game().startGame(completeDeck(), false, 7, 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void startGameNegativeNumDraw() {
        game().startGame(completeDeck(), false, 7, -5);
    }

    @Test(expected = IllegalArgumentException.class)
    public void startGameTooLargeNumDraw() {
        final int numRows = Deck.MAX_NUM_RAWS;
        final int maxNumDraw = Deck.SIZE - Deck.getNumPyramidCards(numRows);
        final int numDraw = maxNumDraw + 1;
        game().startGame(completeDeck(), false, numRows, numDraw);
    }

    //    discardDraw tests
    @Test(expected = IllegalStateException.class)
    public void discardDrawWhenGameNotStarted() {
        PyramidSolitaireModel<Card> g = game();
        g.discardDraw(0);
        g.startGame(completeDeck(), false, 3, 3);
    }

    @Test(expected = IllegalArgumentException.class)
    public void discardDrawNegativeDrawIndex() {
        PyramidSolitaireModel<Card> g = game();
        g.startGame(completeDeck(), false, 3, 3);
        g.discardDraw(-2);
    }

    @Test(expected = IllegalArgumentException.class)
    public void discardDrawOutOfIndexDrawIndex() {
        PyramidSolitaireModel<Card> g = game();
        g.startGame(completeDeck(), false, 3, 3);
//        currently available draw card's indices: 0,1,2
        g.discardDraw(3);
    }

    @Test(expected = IllegalArgumentException.class)
    public void discardDrawWhenEmptyStock() {
        final int numRows = Deck.MAX_NUM_RAWS;
//        Max numDraw, Empty Stock
        final int numDraw = Deck.SIZE - Deck.getNumPyramidCards(numRows);
        PyramidSolitaireModel<Card> g = game();
        g.startGame(completeDeck(), false, numRows, numDraw);
        g.discardDraw(0);
    }

    //    getNumRows tests
    @Test
    public void getNumRowsWhenGameNotStarted() {
        assertEquals(-1, game().getNumRows());
    }

    @Test
    public void getNumRowsAfterGameStarted() {
        int numRows = 3;
        PyramidSolitaireModel<Card> g = game();
        g.startGame(completeDeck(), false, numRows, 3);
        assertEquals(numRows, g.getNumRows());
    }

    //    getNumDraw tests
    @Test
    public void getNumDrawWhenGameNotStarted() {
        assertEquals(-1, game().getNumDraw());
    }

    @Test
    public void getNumDrawAfterGameStarted() {
        int numDraw = 3;
        PyramidSolitaireModel<Card> g = game();
        g.startGame(completeDeck(), false, 3, numDraw);
        assertEquals(numDraw, g.getNumDraw());
    }

    //    getRowWidth tests
    @Test
    public void getRowWidthAllRows() {
        int numRows = 4;
        PyramidSolitaireModel<Card> g = game();
        g.startGame(completeDeck(), false, numRows, 3);
        for (int i = 0; i < numRows; i++) {
            assertEquals(i + 1, g.getRowWidth(i));
        }
    }

    @Test(expected = IllegalArgumentException.class)
    public void getRowWidthNegativeRow() {
        PyramidSolitaireModel<Card> g = game();
        g.startGame(completeDeck(), false, 3, 3);
        g.getRowWidth(-2);
    }

    @Test(expected = IllegalArgumentException.class)
    public void getRowWidthOutOfIndexRow() {
        int numRows = 4;
        PyramidSolitaireModel<Card> g = game();
        g.startGame(completeDeck(), false, numRows, 3);
        g.getRowWidth(numRows);
    }

    @Test(expected = IllegalStateException.class)
    public void getRowWidthWhenGameNotStarted() {
        game().getRowWidth(0);
    }

    //    isGameOver tests
    @Test
    public void isGameOverAfterGameStarted() {
        PyramidSolitaireModel<Card> g = game();
        g.startGame(completeDeck(), false, 3, 3);
        assertFalse(g.isGameOver());
    }

    @Test(expected = IllegalStateException.class)
    public void isGameOverWhenGameNotStarted() {
        game().isGameOver();
    }

    //    getScore tests
    @Test
    public void getScoreAfterGameStarted() {
//        in the completeDeck, cards are dealt as follows: Aces, Twos, Threes, ... etc
        final int numRows = 4;
        final int numPyramidCards = Deck.getNumPyramidCards(numRows);
        int score = 0, cardVal = 1;
        for (int i = 0; i < numPyramidCards / 4; i++) {
            score += cardVal * 4;
            cardVal++;
        }
        score += cardVal * (numPyramidCards % 4);

        PyramidSolitaireModel<Card> g = game();
        g.startGame(completeDeck(), false, numRows, 3);
        assertEquals(score, g.getScore());
    }

    @Test(expected = IllegalStateException.class)
    public void getScoreWhenGameNotStarted() {
        game().getScore();
    }

    //    getCardAt tests
    @Test
    public void getCardAtAllPyramidCards() {
        int numRows = 4;
        List<Card> deck = completeDeck();
        PyramidSolitaireModel<Card> g = game();
        g.startGame(deck, false, numRows, 3);
        for (int r = 0; r < numRows; r++) {
            int firstCardInRow = r * (r + 1) / 2;
            for (int c = 0; c < r + 1; c++) {
                assertEquals(deck.get(firstCardInRow + c), g.getCardAt(r, c));
            }
        }
    }

    @Test(expected = IllegalArgumentException.class)
    public void getCardAtNegativeRow() {
        PyramidSolitaireModel<Card> g = game();
        g.startGame(completeDeck(), false, 3, 3);
        g.getCardAt(-1, 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void getCardAtNegativeCard() {
        PyramidSolitaireModel<Card> g = game();
        g.startGame(completeDeck(), false, 3, 3);
        g.getCardAt(0, -1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void getCardAtOutOfIndexRow() {
        int numRows = 3;
        PyramidSolitaireModel<Card> g = game();
        g.startGame(completeDeck(), false, numRows, 3);
        g.getCardAt(numRows, 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void getCardAtOutOfIndexCard() {
        PyramidSolitaireModel<Card> g = game();
        g.startGame(completeDeck(), false, 3, 3);
        g.getCardAt(0, 1);
    }

    @Test(expected = IllegalStateException.class)
    public void getCardAtWhenGameNotStarted() {
        game().getCardAt(0, 0);
    }

    //    getDrawCards tests
    @Test
    public void getDrawCardsAfterGameStarted() {
        final int numRows = 3;
        final int numDraw = 3;
        final int numPyramidCards = Deck.getNumPyramidCards(numRows);
        List<Card> deck = completeDeck();
        List<Card> drawCards = new ArrayList<>();
        for (int i = numPyramidCards; i < numPyramidCards + numDraw; i++) {
            drawCards.add(new Card(deck.get(i).rank(), deck.get(i).suit()));
        }

        PyramidSolitaireModel<Card> g = game();
        g.startGame(deck, false, numRows, numDraw);
        assertEquals(drawCards, g.getDrawCards());
    }

    @Test(expected = IllegalStateException.class)
    public void getDrawCardsWhenGameNotStarted() {
        game().getDrawCards();
    }

    //    remove(row1,card1,row2,card2) tests
    @Test(expected = IllegalStateException.class)
    public void removeWhenGameNotStarted() {
        game().remove(3, 3, 4, 4);
    }

    @Test(expected = IllegalArgumentException.class)
    public void removeNegativeRow1() {
        PyramidSolitaireModel<Card> g = game();
        g.startGame(completeDeck(), false, 3, 3);
        g.remove(-2, 0, 2, 1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void removeNegativeRow2() {
        PyramidSolitaireModel<Card> g = game();
        g.startGame(completeDeck(), false, 3, 3);
        g.remove(2, 0, -3, 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void removeNegativeCard1() {
        PyramidSolitaireModel<Card> g = game();
        g.startGame(completeDeck(), false, 3, 3);
        g.remove(2, -1, 2, 1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void removeNegativeCard2() {
        PyramidSolitaireModel<Card> g = game();
        g.startGame(completeDeck(), false, 3, 3);
        g.remove(2, 1, 2, -4);
    }

    @Test(expected = IllegalArgumentException.class)
    public void removeOutOfIndexRow1() {
        PyramidSolitaireModel<Card> g = game();
        g.startGame(completeDeck(), false, 3, 3);
        g.remove(4, 0, 2, 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void removeOutOfIndexRow2() {
        PyramidSolitaireModel<Card> g = game();
        g.startGame(completeDeck(), false, 3, 3);
        g.remove(2, 0, 3, 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void removeOutOfIndexCard1() {
        PyramidSolitaireModel<Card> g = game();
        g.startGame(completeDeck(), false, 3, 3);
        g.remove(2, 3, 2, 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void removeOutOfIndexCard2() {
        PyramidSolitaireModel<Card> g = game();
        g.startGame(completeDeck(), false, 3, 3);
        g.remove(2, 0, 2, 3);
    }

    @Test(expected = IllegalArgumentException.class)
    public void removeUnexposedCards() {
        PyramidSolitaireModel<Card> g = game();
        g.startGame(completeDeck(), false, 3, 3);
        g.remove(1, 0, 1, 1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void removeUnmatched() {
        PyramidSolitaireModel<Card> g = game();
        g.startGame(completeDeck(), false, 3, 3);
//        remove Ace with Two is invalid move, they are not matched to 13
        g.remove(2, 0, 2, 1);
    }

    //    remove(row,card) tests
    @Test(expected = IllegalStateException.class)
    public void removeSingleCardWhenGameNotStarted() {
        game().remove(3, 3);
    }

    @Test(expected = IllegalArgumentException.class)
    public void removeSingleCardNegativeRow() {
        PyramidSolitaireModel<Card> g = game();
        g.startGame(completeDeck(), false, 3, 3);
        g.remove(-2, 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void removeSingleCardNegativeCard() {
        PyramidSolitaireModel<Card> g = game();
        g.startGame(completeDeck(), false, 3, 3);
        g.remove(2, -1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void removeSingleCardOutOfIndexRow() {
        PyramidSolitaireModel<Card> g = game();
        g.startGame(completeDeck(), false, 3, 3);
        g.remove(3, 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void removeSingleCardOutOfIndexCard() {
        PyramidSolitaireModel<Card> g = game();
        g.startGame(completeDeck(), false, 3, 3);
        g.remove(2, 3);
    }

    @Test(expected = IllegalArgumentException.class)
    public void removeSingleCardUnexposedCard() {
        PyramidSolitaireModel<Card> g = game();
        g.startGame(completeDeck(), false, 3, 3);
        g.remove(1, 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void removeSingleCardNotKing() {
        PyramidSolitaireModel<Card> g = game();
        g.startGame(completeDeck(), false, 3, 3);
//        position 2,0 corresponds to an Ace in the complete deck
        g.remove(2, 0);
    }

    //    removeUsingDraw tests
    @Test(expected = IllegalStateException.class)
    public void removeUsingDrawWhenGameNotStarted() {
        game().removeUsingDraw(3, 3, 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void removeUsingDrawNegativeRow() {
        PyramidSolitaireModel<Card> g = game();
        g.startGame(completeDeck(), false, 3, 3);
        g.removeUsingDraw(0, -1, 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void removeUsingDrawNegativeCard() {
        PyramidSolitaireModel<Card> g = game();
        g.startGame(completeDeck(), false, 3, 3);
        g.removeUsingDraw(0, 2, -1);
    }

    @Test(expected = IllegalArgumentException.class)
    public void removeUsingDrawNegativeDrawIndex() {
        PyramidSolitaireModel<Card> g = game();
        g.startGame(completeDeck(), false, 3, 3);
        g.removeUsingDraw(-1, 2, 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void removeUsingDrawOutOfIndexRow() {
        PyramidSolitaireModel<Card> g = game();
        g.startGame(completeDeck(), false, 3, 3);
        g.removeUsingDraw(0, 3, 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void removeUsingDrawOutOfIndexCard() {
        PyramidSolitaireModel<Card> g = game();
        g.startGame(completeDeck(), false, 3, 3);
        g.removeUsingDraw(0, 2, 3);
    }

    @Test(expected = IllegalArgumentException.class)
    public void removeUsingDrawOutOfIndexDraw() {
        PyramidSolitaireModel<Card> g = game();
        g.startGame(completeDeck(), false, 3, 3);
        g.removeUsingDraw(3, 2, 0);
    }

    @Test(expected = IllegalArgumentException.class)
    public void removeUsingDrawUnexposedCard() {
        PyramidSolitaireModel<Card> g = game();
        g.startGame(completeDeck(), false, 3, 3);
        g.removeUsingDraw(0, 1, 0);
    }

    //    Interconnected Tests
    @Test
    public void removeKing() {
        List<Card> deck = completeDeck();
        deck.set(3, new Card(Rank.King, Suit.Diamond));
        deck.set(deck.size() - 1, new Card(Rank.Ace, Suit.Diamond));
        PyramidSolitaireModel<Card> g = game();
        g.startGame(deck, false, 3, 3);
        g.remove(2, 0);
        assertNull(g.getCardAt(2, 0));
    }

    private void removeFirstTwoExposedCards(List<Card> deck) { // helper method for remove two cards
        PyramidSolitaireModel<Card> g = game();
        g.startGame(deck, false, 3, 3);
        g.remove(2, 0, 2, 1);
        assertNull(g.getCardAt(2, 0));
        assertNull(g.getCardAt(2, 1));
    }

    @Test
    public void removeAceWithQueen() {
        List<Card> deck = completeDeck();
        deck.set(4, new Card(Rank.Queen, Suit.Club));
        deck.set(44, new Card(Rank.Two, Suit.Club));
        removeFirstTwoExposedCards(deck);
    }

    @Test
    public void removeTwoWithJack() {
        List<Card> deck = completeDeck();
        deck.set(3, new Card(Rank.Jack, Suit.Club));
        deck.set(40, new Card(Rank.Ace, Suit.Diamond));
        removeFirstTwoExposedCards(deck);
    }

    @Test
    public void removeThreeWithTen() {
        List<Card> deck = completeDeck();
        deck.set(3, new Card(Rank.Three, Suit.Club));
        deck.set(4, new Card(Rank.Ten, Suit.Club));
        deck.set(8, new Card(Rank.Ace, Suit.Diamond));
        deck.set(36, new Card(Rank.Two, Suit.Club));
        removeFirstTwoExposedCards(deck);
    }

    @Test
    public void removeFourWithNine() {
        List<Card> deck = completeDeck();
        deck.set(3, new Card(Rank.Four, Suit.Club));
        deck.set(4, new Card(Rank.Nine, Suit.Club));
        deck.set(12, new Card(Rank.Ace, Suit.Diamond));
        deck.set(32, new Card(Rank.Two, Suit.Club));
        removeFirstTwoExposedCards(deck);
    }

    @Test
    public void removeFiveWithEight() {
        List<Card> deck = completeDeck();
        deck.set(3, new Card(Rank.Five, Suit.Club));
        deck.set(4, new Card(Rank.Eight, Suit.Club));
        deck.set(16, new Card(Rank.Ace, Suit.Diamond));
        deck.set(28, new Card(Rank.Two, Suit.Club));
        removeFirstTwoExposedCards(deck);
    }

    @Test
    public void removeSixWithSeven() {
        List<Card> deck = completeDeck();
        deck.set(3, new Card(Rank.Six, Suit.Club));
        deck.set(4, new Card(Rank.Seven, Suit.Club));
        deck.set(20, new Card(Rank.Ace, Suit.Diamond));
        deck.set(24, new Card(Rank.Two, Suit.Club));
        removeFirstTwoExposedCards(deck);
    }

    @Test
    public void isGameOverWhenPlayerWon() {
        List<Card> deck = completeDeck();
        deck.set(0, new Card(Rank.King, Suit.Diamond));
        deck.set(deck.size() - 1, new Card(Rank.Ace, Suit.Club));
        PyramidSolitaireModel<Card> g = game();
        g.startGame(deck, false, 1, 3);
        g.remove(0, 0);
        assertNull(g.getCardAt(0, 0));
        assertTrue(g.isGameOver());
    }

    @Test
    public void getRowWidthAfterRemovingCards() {
        List<Card> deck = completeDeck();
        deck.set(3, new Card(Rank.Six, Suit.Club));
        deck.set(4, new Card(Rank.Seven, Suit.Club));
        deck.set(20, new Card(Rank.Ace, Suit.Diamond));
        deck.set(24, new Card(Rank.Two, Suit.Club));
        PyramidSolitaireModel<Card> g = game();
        g.startGame(deck, false, 3, 3);
        assertEquals(3, g.getRowWidth(2));
        g.remove(2, 0, 2, 1);
        assertEquals(3, g.getRowWidth(2));
    }

    @Test
    public void getScoreAfterRemovingCards() {
        List<Card> deck = completeDeck();
        deck.set(3, new Card(Rank.Six, Suit.Club));
        deck.set(4, new Card(Rank.Seven, Suit.Club));
        deck.set(20, new Card(Rank.Ace, Suit.Diamond));
        deck.set(24, new Card(Rank.Two, Suit.Club));
//        3 Aces + 1 Six + 1 Seven + 1 Two => 18
        int score = 3 + 6 + 7 + 2;
        PyramidSolitaireModel<Card> g = game();
        g.startGame(deck, false, 3, 3);
        assertEquals(score, g.getScore());
        g.remove(2, 0, 2, 1);
        score -= 6 + 7;
        assertEquals(score, g.getScore());
    }

    @Test
    public void discardDrawTest() {
        PyramidSolitaireModel<Card> g = game();
        g.startGame(completeDeck(), false, 3, 3);
        List<Card> drawCards = new ArrayList<>();
        drawCards.add(new Card(Rank.Two, Suit.Spade));
        drawCards.add(new Card(Rank.Two, Suit.Diamond));
        drawCards.add(new Card(Rank.Three, Suit.Club));
        assertEquals(drawCards, g.getDrawCards());
        g.discardDraw(0);
        drawCards.set(0, new Card(Rank.Three, Suit.Heart));
        assertEquals(drawCards, g.getDrawCards());
    }

    @Test
    public void removeUsingDrawTest() {
        List<Card> deck = completeDeck();
        deck.set(6, new Card(Rank.Queen, Suit.Club));
        deck.set(44, new Card(Rank.Two, Suit.Spade));
        PyramidSolitaireModel<Card> g = game();
        g.startGame(deck, false, 3, 3);
        List<Card> drawCards = new ArrayList<>();
        drawCards.add(new Card(Rank.Queen, Suit.Club));
        drawCards.add(new Card(Rank.Two, Suit.Diamond));
        drawCards.add(new Card(Rank.Three, Suit.Club));
        assertEquals(drawCards, g.getDrawCards());
        g.removeUsingDraw(0, 2, 0);
        drawCards.set(0, new Card(Rank.Three, Suit.Heart));
        assertEquals(drawCards, g.getDrawCards());
        assertNull(g.getCardAt(2, 0));
    }

    @Test
    public void removeUsingDrawWhenEmptyStock() {
        final int numRows = 3;
        final int numDraw = Deck.SIZE - Deck.getNumPyramidCards(numRows);
        List<Card> deck = completeDeck();
        deck.set(6, new Card(Rank.Queen, Suit.Club));
        deck.set(44, new Card(Rank.Two, Suit.Spade));
        PyramidSolitaireModel<Card> g = game();
        g.startGame(deck, false, numRows, numDraw);
        assertEquals(numDraw, g.getNumDraw());
        assertEquals(numDraw, g.getDrawCards().size());
        g.removeUsingDraw(0, 2, 0);
        assertNull(g.getCardAt(2, 0));
        assertEquals(numDraw, g.getNumDraw());
        assertEquals(numDraw - 1, g.getDrawCards().size());
    }

    protected abstract PyramidSolitaireModel<Card> game();

    public static final class BasicPyramidSolitaireTest extends PyramidSolitaireModelTest {
        @Override
        protected PyramidSolitaireModel<Card> game() {
            return new BasicPyramidSolitaire();
        }
    }
}
