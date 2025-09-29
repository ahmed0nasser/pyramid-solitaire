package cs3500.pyramidsolitaire.model.hw02;

public enum Suit {
    Club('♣'), Heart('♥'), Spade('♠'), Diamond('♦');

    private final char suit;

    Suit(char suit) {
        this.suit = suit;
    }

    @Override
    public String toString() {
        return String.valueOf(suit);
    }
}
