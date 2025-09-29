import cs3500.pyramidsolitaire.model.hw02.Card;
import cs3500.pyramidsolitaire.model.hw02.Deck;
import cs3500.pyramidsolitaire.model.hw02.Rank;
import cs3500.pyramidsolitaire.model.hw02.Suit;
import cs3500.pyramidsolitaire.model.hw04.RelaxedPyramidSolitaire;
import org.junit.Test;


import java.util.List;

import static org.junit.Assert.*;

public class RelaxedPyramidSolitaireTest {
    @Test
    public void testRemoveTwoMatchedCardsWithOneCoveringTheOther() {
        List<Card> deck = Deck.completeDeck();
        deck.set(1, new Card(Rank.Queen, Suit.Club));
        deck.set(44, new Card(Rank.Ace, Suit.Heart));
        deck.set(2, new Card(Rank.King, Suit.Club));
        deck.set(48, new Card(Rank.Ace, Suit.Spade));
        RelaxedPyramidSolitaire game = new RelaxedPyramidSolitaire();
        game.startGame(deck, false, 2, 3);

        game.remove(1,1);   // remove the king

        assertNotNull(game.getCardAt(1,0));
        assertNotNull(game.getCardAt(0,0));

        // remove queen and ace when queen covers the ace
        game.remove(1,0,0,0);
        assertNull(game.getCardAt(1,0));
        assertNull(game.getCardAt(0,0));

        // the game ends, player wins
        assertTrue(game.isGameOver());
        assertEquals(0,game.getScore());
    }

    @Test
    public void testRemoveTwoMatchedCardsWithOneCoveringTheOtherReversed() {
        List<Card> deck = Deck.completeDeck();
        deck.set(1, new Card(Rank.Queen, Suit.Club));
        deck.set(44, new Card(Rank.Ace, Suit.Heart));
        deck.set(2, new Card(Rank.King, Suit.Club));
        deck.set(48, new Card(Rank.Ace, Suit.Spade));
        RelaxedPyramidSolitaire game = new RelaxedPyramidSolitaire();
        game.startGame(deck, false, 2, 3);

        game.remove(1,1);   // remove the king

        assertNotNull(game.getCardAt(1,0));
        assertNotNull(game.getCardAt(0,0));

        // remove ace and queen when queen covers the ace
        game.remove(0,0,1,0);
        assertNull(game.getCardAt(1,0));
        assertNull(game.getCardAt(0,0));

        // the game ends, player wins
        assertTrue(game.isGameOver());
        assertEquals(0,game.getScore());
    }

    @Test (expected = IllegalArgumentException.class)
    public void testRemoveTwoUnmatchedCardsWithOneCoveringTheOther() {
        List<Card> deck = Deck.completeDeck();
        deck.set(1, new Card(Rank.Jack, Suit.Club));
        deck.set(40, new Card(Rank.Ace, Suit.Heart));
        deck.set(2, new Card(Rank.King, Suit.Club));
        deck.set(48, new Card(Rank.Ace, Suit.Spade));
        RelaxedPyramidSolitaire game = new RelaxedPyramidSolitaire();
        game.startGame(deck, false, 2, 3);

        game.remove(1,1);   // remove the king

        assertNotNull(game.getCardAt(1,0));
        assertNotNull(game.getCardAt(0,0));

        // remove jack and ace when jack covers the ace
        game.remove(1,0,0,0);
    }

    @Test (expected = IllegalArgumentException.class)
    public void testRemoveTwoUnmatchedCardsWithOneCoveringTheOtherReversed() {
        List<Card> deck = Deck.completeDeck();
        deck.set(1, new Card(Rank.Jack, Suit.Club));
        deck.set(40, new Card(Rank.Ace, Suit.Heart));
        deck.set(2, new Card(Rank.King, Suit.Club));
        deck.set(48, new Card(Rank.Ace, Suit.Spade));
        RelaxedPyramidSolitaire game = new RelaxedPyramidSolitaire();
        game.startGame(deck, false, 2, 3);

        game.remove(1,1);   // remove the king

        assertNotNull(game.getCardAt(1,0));
        assertNotNull(game.getCardAt(0,0));

        // remove ace and jack when jack covers the ace
        game.remove(0,0,1,0);
    }
}
