package cs3500.pyramidsolitaire.model.hw04;

import cs3500.pyramidsolitaire.model.hw02.Card;
import cs3500.pyramidsolitaire.model.hw02.Deck;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DoubleDeck {
    public static final int SIZE = Deck.SIZE * 2;
    public static final int MAX_NUM_RAWS = 8;

    public static boolean isValidDoubleDeck(List<Card> deck) {
        if (deck == null) return false;
        if (deck.size() != SIZE) return false;

        Map<Card, Integer> freqMap = new HashMap<>();

//      count every card's occurrences
        for (Card c : deck) {
            freqMap.put(c, freqMap.getOrDefault(c, 0) + 1);
        }
//      check whether every card in the complete deck is found twice or not
        for (Card c : Deck.completeDeck()) {
            if (freqMap.getOrDefault(c, 0) != 2) return false;
        }
        return true;
    }

    public static List<Card> completeDoubleDeck() {
        List<Card> doubleDeck = Deck.completeDeck();
        doubleDeck.addAll(Deck.completeDeck());
        assert doubleDeck.size() == SIZE;
        return doubleDeck;
    }

    public static int getNumTriPeaksCards(int numRows) {
        final double x = Math.floorDiv(numRows, 2);  // topHalfHeight
        final double y = numRows - x;  // bottomHalfHeight
        return (int)(3*x*(y + (x+1)/2) + y*(y+1)/2);
    }
}
