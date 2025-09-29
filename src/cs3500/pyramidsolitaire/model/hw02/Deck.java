package cs3500.pyramidsolitaire.model.hw02;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Deck {
    public static final int SIZE = 52;
    public static final int MAX_NUM_RAWS = 9;

    public static List<Card> completeDeck() {
        List<Card> deck = new ArrayList<>();
//        Aces
        deck.add(new Card(Rank.Ace, Suit.Club));    // 0
        deck.add(new Card(Rank.Ace, Suit.Heart));    // 1
        deck.add(new Card(Rank.Ace, Suit.Spade));    // 2
        deck.add(new Card(Rank.Ace, Suit.Diamond));    // 3
//        Twos
        deck.add(new Card(Rank.Two, Suit.Club));    // 4
        deck.add(new Card(Rank.Two, Suit.Heart));    // 5
        deck.add(new Card(Rank.Two, Suit.Spade));    // 6
        deck.add(new Card(Rank.Two, Suit.Diamond));    // 7
//        Threes
        deck.add(new Card(Rank.Three, Suit.Club));    // 8
        deck.add(new Card(Rank.Three, Suit.Heart));    // 9
        deck.add(new Card(Rank.Three, Suit.Spade));    // 10
        deck.add(new Card(Rank.Three, Suit.Diamond));    // 11
//        Fours
        deck.add(new Card(Rank.Four, Suit.Club));    // 12
        deck.add(new Card(Rank.Four, Suit.Heart));    // 13
        deck.add(new Card(Rank.Four, Suit.Spade));    // 14
        deck.add(new Card(Rank.Four, Suit.Diamond));    // 15
//        Fives
        deck.add(new Card(Rank.Five, Suit.Club));    // 16
        deck.add(new Card(Rank.Five, Suit.Heart));    // 17
        deck.add(new Card(Rank.Five, Suit.Spade));    // 18
        deck.add(new Card(Rank.Five, Suit.Diamond));    // 19
//        Sixes
        deck.add(new Card(Rank.Six, Suit.Club));    // 20
        deck.add(new Card(Rank.Six, Suit.Heart));    // 21
        deck.add(new Card(Rank.Six, Suit.Spade));    // 22
        deck.add(new Card(Rank.Six, Suit.Diamond));    // 23
//        Sevens
        deck.add(new Card(Rank.Seven, Suit.Club));    // 24
        deck.add(new Card(Rank.Seven, Suit.Heart));    // 25
        deck.add(new Card(Rank.Seven, Suit.Spade));    // 26
        deck.add(new Card(Rank.Seven, Suit.Diamond));    // 27
//        Eights
        deck.add(new Card(Rank.Eight, Suit.Club));    // 28
        deck.add(new Card(Rank.Eight, Suit.Heart));    // 29
        deck.add(new Card(Rank.Eight, Suit.Spade));    // 30
        deck.add(new Card(Rank.Eight, Suit.Diamond));    // 31
//        Nines
        deck.add(new Card(Rank.Nine, Suit.Club));    // 32
        deck.add(new Card(Rank.Nine, Suit.Heart));    // 33
        deck.add(new Card(Rank.Nine, Suit.Spade));    // 34
        deck.add(new Card(Rank.Nine, Suit.Diamond));    // 35
//        Tens
        deck.add(new Card(Rank.Ten, Suit.Club));    // 36
        deck.add(new Card(Rank.Ten, Suit.Heart));    // 37
        deck.add(new Card(Rank.Ten, Suit.Spade));    // 38
        deck.add(new Card(Rank.Ten, Suit.Diamond));    // 39
//        Jacks
        deck.add(new Card(Rank.Jack, Suit.Club));    // 40
        deck.add(new Card(Rank.Jack, Suit.Heart));    // 41
        deck.add(new Card(Rank.Jack, Suit.Spade));    // 42
        deck.add(new Card(Rank.Jack, Suit.Diamond));    // 43
//        Queens
        deck.add(new Card(Rank.Queen, Suit.Club));    // 44
        deck.add(new Card(Rank.Queen, Suit.Heart));    // 45
        deck.add(new Card(Rank.Queen, Suit.Spade));    // 46
        deck.add(new Card(Rank.Queen, Suit.Diamond));    // 47
//        Kings
        deck.add(new Card(Rank.King, Suit.Club));    // 48
        deck.add(new Card(Rank.King, Suit.Heart));    // 49
        deck.add(new Card(Rank.King, Suit.Spade));    // 50
        deck.add(new Card(Rank.King, Suit.Diamond));    // 51

        return deck;
    }

    public static boolean isValidDeck(List<Card> deck) {
        if (deck == null) return false;
        if (deck.size() != SIZE) return false;

        Map<Card, Boolean> map = new HashMap<>();
        for (Card c : completeDeck()) {
            map.put(c, false);
        }

        for (Card c : deck) {
            if (map.get(c)) return false;
            map.put(c, true);
        }
        return true;
    }

    public static int getNumPyramidCards(int numRows) {
        return numRows * (numRows + 1) / 2;
    }


    public static int getNumCardsAfterDealing(int numRows) {
        return SIZE - getNumPyramidCards(numRows);
    }

}
