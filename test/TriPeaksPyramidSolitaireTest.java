import cs3500.pyramidsolitaire.model.hw02.Card;
import cs3500.pyramidsolitaire.model.hw02.Deck;
import cs3500.pyramidsolitaire.model.hw02.Rank;
import cs3500.pyramidsolitaire.model.hw02.Suit;
import cs3500.pyramidsolitaire.model.hw04.TriPeaksPyramidSolitaire;
import org.junit.Test;


import java.util.List;

import static cs3500.pyramidsolitaire.model.hw04.DoubleDeck.*;
import static org.junit.Assert.*;

public class TriPeaksPyramidSolitaireTest {
    @Test (expected = IllegalArgumentException.class)
    public void testStartGameWithOneDeck() {
        new TriPeaksPyramidSolitaire().startGame(Deck.completeDeck(),false, 7,3);
    }

    @Test (expected = IllegalArgumentException.class)
    public void testStartGameWithOneDeckAndFewMoreCards() {
        List<Card> deck =  Deck.completeDeck();
        deck.add(new Card(Rank.Ten, Suit.Spade));
        deck.add(new Card(Rank.Ten, Suit.Diamond));
        deck.add(new Card(Rank.Jack, Suit.Club));
        deck.add(new Card(Rank.Jack, Suit.Heart));

        new TriPeaksPyramidSolitaire().startGame(deck,false, 7,3);
    }

    @Test (expected = IllegalArgumentException.class)
    public void testStartGameWithDoubleDeckAndFewMoreCards() {
        List<Card> deck = completeDoubleDeck();
        deck.add(new Card(Rank.Ten, Suit.Spade));
        deck.add(new Card(Rank.Ten, Suit.Diamond));
        deck.add(new Card(Rank.Jack, Suit.Club));
        deck.add(new Card(Rank.Jack, Suit.Heart));

        new TriPeaksPyramidSolitaire().startGame(deck,false, 7,3);
    }

    @Test (expected = IllegalArgumentException.class)
    public void testStartGameWithNumRowsExceedsMax() {
        new TriPeaksPyramidSolitaire().startGame(completeDoubleDeck(),false, MAX_NUM_RAWS +1,3);
    }

    @Test
    public void testStartGameWithNumRowsEqualsMax() {
        TriPeaksPyramidSolitaire game = new TriPeaksPyramidSolitaire();

        game.startGame(completeDoubleDeck(),false, MAX_NUM_RAWS,3);
        assertEquals(MAX_NUM_RAWS, game.getNumRows());
    }

    @Test (expected = IllegalArgumentException.class)
    public void testStartGameWithNumDrawExceedsMax() {
        final int numRaws = 7;
        final int maxNumDraw = SIZE - getNumTriPeaksCards(numRaws); 
        
        new TriPeaksPyramidSolitaire().startGame(completeDoubleDeck(),false, numRaws,maxNumDraw + 1);
    }

    @Test
    public void testStartGameWithNumDrawEqualsMax() {
        final int numRaws = 7;
        final int maxNumDraw = SIZE - getNumTriPeaksCards(numRaws);
        TriPeaksPyramidSolitaire game = new TriPeaksPyramidSolitaire();

        game.startGame(completeDoubleDeck(),false, numRaws,maxNumDraw);
        assertEquals(maxNumDraw, game.getNumDraw());
    }

    @Test
    public void testStartGameWithDoubleDeck() {
        TriPeaksPyramidSolitaire game = new TriPeaksPyramidSolitaire();
        game.startGame(completeDoubleDeck(), false, 3,3);
        assertTrue(isValidDoubleDeck(game.getDeck()));
    }

    @Test
    public void testStartGameWithShuffledDoubleDeck() {
        TriPeaksPyramidSolitaire game = new TriPeaksPyramidSolitaire();
        game.startGame(completeDoubleDeck(), true, 7,3);
        assertTrue(isValidDoubleDeck(game.getDeck()));
    }

    @Test
    public void testGetRowWidthAllValidRows() {
        for (int i = 1; i <= MAX_NUM_RAWS; i++) {
            testGetRowWidthAllRows(i);
        }
    }

    private void testGetRowWidthAllRows(int numRows) {
        TriPeaksPyramidSolitaire game = new TriPeaksPyramidSolitaire();
        game.startGame(completeDoubleDeck(), false, numRows,3);
        final int topHalfHeight = Math.floorDiv(numRows,2);
//        top half
        for (int i = 0; i < topHalfHeight; i++) {
            assertEquals((i+1)*3, game.getRowWidth(i));
        }
//        bottom half
        for (int i = topHalfHeight; i < numRows; i++) {
            assertEquals(topHalfHeight*2 + i + 1, game.getRowWidth(i));
        }
    }
}
