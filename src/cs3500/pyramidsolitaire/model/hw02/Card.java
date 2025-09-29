package cs3500.pyramidsolitaire.model.hw02;

import static java.lang.String.format;

public record Card(Rank rank, Suit suit) {
    public int getValue() {
        return rank.getValue();
    }

    @Override
    public String toString() {
        return rank.toString() + suit.toString() + (getValue() == 10 ? "" : " ");
    }

}
