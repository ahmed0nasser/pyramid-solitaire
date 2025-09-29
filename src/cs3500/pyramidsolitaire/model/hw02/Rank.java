package cs3500.pyramidsolitaire.model.hw02;

public enum Rank {
    Ace(1),
    Two(2),
    Three(3),
    Four(4),
    Five(5),
    Six(6),
    Seven(7),
    Eight(8),
    Nine(9),
    Ten(10),
    Jack(11),
    Queen(12),
    King(13);
    private final int value;

    Rank(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    @Override
    public String toString() {
        return switch (this) {
            case Rank.Ace -> "A";
            case Rank.Jack -> "J";
            case Rank.Queen -> "Q";
            case Rank.King -> "K";
            default -> String.valueOf(getValue());
        };
    }
}
