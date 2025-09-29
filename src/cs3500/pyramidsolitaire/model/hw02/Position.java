package cs3500.pyramidsolitaire.model.hw02;

/**
 * Container for row and card describes a position on the board.
 * Also, can describe draw cards when row is {@code getNumRows()} and card is the drawIndex
 */
public record Position(int row, int card) {
}