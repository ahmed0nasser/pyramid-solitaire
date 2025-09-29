package cs3500.pyramidsolitaire.view;

import cs3500.pyramidsolitaire.model.hw02.PyramidSolitaireModel;

public final class TriPeaksPyramidSolitaireTextualView extends PyramidSolitaireTextualView {

    public TriPeaksPyramidSolitaireTextualView(PyramidSolitaireModel<?> model) {
        super(model);
    }

    public TriPeaksPyramidSolitaireTextualView(PyramidSolitaireModel<?> model, Appendable out) {
        super(model, out);
    }

    protected String inBetweenSpaces(int row, int card) {
        final int topHalfHeight = Math.floorDiv(model.getNumRows(), 2);
        if (row < topHalfHeight-1  && (card+1)%(row+1) == 0) {
            final int spaces = switch (model.getNumRows()) {
                case 8 -> 13;
                case 7,6 -> 9;
                case 5,4 -> 5;
                default -> 1;
            };
            return " ".repeat(spaces - 4*row);
        }
        return " ";
    }
}
