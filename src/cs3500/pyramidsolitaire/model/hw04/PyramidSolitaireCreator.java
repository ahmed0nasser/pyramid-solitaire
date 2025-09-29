package cs3500.pyramidsolitaire.model.hw04;

import cs3500.pyramidsolitaire.model.hw02.BasicPyramidSolitaire;
import cs3500.pyramidsolitaire.model.hw02.Card;
import cs3500.pyramidsolitaire.model.hw02.Deck;
import cs3500.pyramidsolitaire.model.hw02.PyramidSolitaireModel;
import cs3500.pyramidsolitaire.view.PyramidSolitaireTextualView;
import cs3500.pyramidsolitaire.view.PyramidSolitaireView;
import cs3500.pyramidsolitaire.view.TriPeaksPyramidSolitaireTextualView;

import java.util.List;

public final class PyramidSolitaireCreator {
    public enum GameType {BASIC, RELAXED, TRIPEAKS}

    static public PyramidSolitaireModel<Card> create(GameType type) {
        return switch (type) {
            case BASIC -> new BasicPyramidSolitaire();
            case RELAXED -> new RelaxedPyramidSolitaire();
            case TRIPEAKS -> new TriPeaksPyramidSolitaire();
        };
    }

    static public PyramidSolitaireView createTextualView(GameType type, PyramidSolitaireModel<Card> model, Appendable out) {
        if (type == GameType.TRIPEAKS)
            return new TriPeaksPyramidSolitaireTextualView(model, out);

        return new PyramidSolitaireTextualView(model, out);
    }

    static public List<Card> createDeck(GameType type) {
        if (type == GameType.TRIPEAKS)
            return DoubleDeck.completeDoubleDeck();

        return Deck.completeDeck();
    }
}
