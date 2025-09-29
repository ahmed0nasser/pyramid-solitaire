package cs3500.pyramidsolitaire.model.hw04;

import cs3500.pyramidsolitaire.model.hw02.BasicPyramidSolitaire;
import cs3500.pyramidsolitaire.model.hw02.Card;

import java.util.List;

public final class TriPeaksPyramidSolitaire extends BasicPyramidSolitaire {
    @Override
    public int getRowWidth(int row) {
        assertPlayingStatus();
        assertValidRow(row);
        final int topHalfHeight = Math.floorDiv(getNumRows(), 2);
        return row < topHalfHeight? (row+1)*3 : topHalfHeight*2 + row+1;
    }

    @Override
    protected void assertValidDeck(List<Card> deck) {
        if (!DoubleDeck.isValidDoubleDeck(deck)) {
            throw new IllegalArgumentException("Invalid deck");
        }
    }

    @Override
    protected void assertValidNumRow(int numRows) {
        if (numRows <= 0 || numRows > DoubleDeck.MAX_NUM_RAWS) {
            throw new IllegalArgumentException("Invalid numRows");
        }
    }

    @Override
    protected int getNumCardsAfterDealing(int numRows) {
        return DoubleDeck.SIZE - DoubleDeck.getNumTriPeaksCards(numRows);
    }
}
