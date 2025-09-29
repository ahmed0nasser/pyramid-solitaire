import cs3500.pyramidsolitaire.controller.PyramidSolitaireController;
import cs3500.pyramidsolitaire.controller.PyramidSolitaireTextualController;
import cs3500.pyramidsolitaire.model.hw02.BasicPyramidSolitaire;
import cs3500.pyramidsolitaire.model.hw02.Card;
import cs3500.pyramidsolitaire.model.hw02.Deck;
import cs3500.pyramidsolitaire.model.hw02.PyramidSolitaireModel;
import cs3500.pyramidsolitaire.model.hw04.DoubleDeck;
import cs3500.pyramidsolitaire.model.hw04.PyramidSolitaireCreator;
import cs3500.pyramidsolitaire.view.PyramidSolitaireTextualView;
import cs3500.pyramidsolitaire.view.PyramidSolitaireView;
import cs3500.pyramidsolitaire.view.TriPeaksPyramidSolitaireTextualView;

import java.io.InputStreamReader;
import java.util.List;

public class PyramidSolitaire {
    public static void main(String[] args) {
        PyramidSolitaireCreator.GameType type = switch (args[0]) {
            case "basic" -> PyramidSolitaireCreator.GameType.BASIC;
            case "relaxed" -> PyramidSolitaireCreator.GameType.RELAXED;
            case "tripeaks" -> PyramidSolitaireCreator.GameType.TRIPEAKS;
            default -> throw new IllegalArgumentException("Invalid game type");
        };
        PyramidSolitaireModel<Card> model = PyramidSolitaireCreator.create(type);
        List<Card> deck = PyramidSolitaireCreator.createDeck(type);
        Appendable out = System.out;
        PyramidSolitaireView view = PyramidSolitaireCreator.createTextualView(type, model, out);
        PyramidSolitaireController controller = new PyramidSolitaireTextualController(new InputStreamReader(System.in), out, view);
        final int numRows, numDraw;
        if (args.length < 3) {
            numRows = 7;
            numDraw = 3;
        } else {
            numRows = Integer.parseInt(args[1]);
            numDraw = Integer.parseInt(args[2]);
        }
        final boolean shuffle = true;
        controller.playGame(model, deck, shuffle, numRows, numDraw);
    }
}
