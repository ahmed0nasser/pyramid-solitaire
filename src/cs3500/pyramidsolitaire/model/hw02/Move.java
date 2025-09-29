package cs3500.pyramidsolitaire.model.hw02;

/**
 * Container for two positions describes a move to match card in {@code pos1} with another one in {@code pos2},
 * Can describe a single card move in {@code pos1} when {@code pos2} is null,
 * Can describe removing with draw card move when {@code pos1} is the draw card, and {@code pos2} is the other card
 */
public record Move(Position pos1, Position pos2) {
    public Move(Position pos1, Position pos2) {
        if (pos2 != null && pos1.row() < pos2.row()) {
            this.pos1 = pos2;
            this.pos2 = pos1;
        } else {
            this.pos1 = pos1;
            this.pos2 = pos2;
        }
    }
}