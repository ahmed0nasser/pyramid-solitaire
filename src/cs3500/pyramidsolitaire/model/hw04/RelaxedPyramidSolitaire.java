package cs3500.pyramidsolitaire.model.hw04;

import cs3500.pyramidsolitaire.model.hw02.BasicPyramidSolitaire;
import cs3500.pyramidsolitaire.model.hw02.Card;
import cs3500.pyramidsolitaire.model.hw02.Move;
import cs3500.pyramidsolitaire.model.hw02.Position;


public final class RelaxedPyramidSolitaire extends BasicPyramidSolitaire {
    /**
     * Do same function as {@link BasicPyramidSolitaire },
     * Additionally, adds possible move if a card covered by only one card and the covering card itself can be matched
     */
    @Override
    protected void updateExposedAndPossibleMovesAt(Position pos) {
        super.updateExposedAndPossibleMovesAt(pos);

        final int aboveRow = pos.row() - 1;
        if (aboveRow < 0) return;

        final int prevCard = pos.card() - 1;
        if (prevCard >= 0) {
            Card c = getCardAt(pos.row(), prevCard);
            if (c != null && matched(c, getCardAt(aboveRow, prevCard))) {
                addPossibleMove(new Move(new Position(pos.row(), prevCard), new Position(aboveRow, prevCard)));
            }
        }
        final int nextCard = pos.card() + 1;
        if (nextCard < getRowWidth(pos.row())) {
            Card c = getCardAt(pos.row(), nextCard);
            if (c != null && matched(c, getCardAt(aboveRow, pos.card()))) {
                addPossibleMove(new Move(new Position(pos.row(), nextCard), new Position(aboveRow, pos.card())));
            }
        }
    }
}
