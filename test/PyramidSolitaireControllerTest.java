import cs3500.pyramidsolitaire.controller.*;
import cs3500.pyramidsolitaire.controller.PyramidSolitaireTextualController;
import cs3500.pyramidsolitaire.view.PyramidSolitaireTextualView;
import cs3500.pyramidsolitaire.model.hw02.*;
import org.junit.Test;

import java.io.StringReader;
import java.util.ArrayList;
import java.util.List;

import static cs3500.pyramidsolitaire.controller.PyramidSolitaireTextualController.*;
import static cs3500.pyramidsolitaire.model.hw02.Deck.*;
import static org.junit.Assert.*;

public abstract class PyramidSolitaireControllerTest {

    @Test(expected = IllegalArgumentException.class)
    public void testNullModel() {
        testPlayGame(null, Deck.completeDeck(), false, 3, 3, inputs(""));
    }

    @Test(expected = IllegalArgumentException.class)
    public void testNullDeck() {
        testPlayGame(createModel(), null, false, 3, 3, inputs(""));
    }

    @Test(expected = IllegalStateException.class)
    public void testCannotStartGameInvalidDeck() {
        List<Card> deck = completeDeck();
        deck.removeFirst();
        deck.addFirst(new Card(Rank.Ten, Suit.Club));
        deck.removeLast();
        deck.addLast(new Card(Rank.Queen, Suit.Diamond));
        testPlayGame(createModel(), deck, false, 3, 3, inputs(""));
    }

    @Test
    public void testRm1() {
        testControllerModelInteraction(inputs(rm1(3, 1)), inputs("q\n"));
    }

    @Test
    public void testRm2() {
        testControllerModelInteraction(inputs(rm2(3, 1, 3, 2)), inputs("q\n"));
    }

    @Test
    public void testRmwd() {
        testControllerModelInteraction(inputs(rmwd(1, 3, 1)), inputs("q\n"));
    }

    @Test
    public void testDd() {
        testControllerModelInteraction(inputs(dd(3)), inputs("q\n"));
    }

    @Test
    public void testMultipleInputs() {
        testControllerModelInteraction(
                inputs(rm1(3, 1)),
                inputs(rm2(3, 2, 3, 3)),
                inputs(rmwd(1, 2, 1)),
                inputs(dd(3)),
                inputs("q\n"));
    }

    @Test
    public void testViewAfterQuitingGame() {
        PyramidSolitaireModel<Card> model = createModel();
        model.startGame(completeDeck(),false,3,3);
        testPlayGame(createModel(),completeDeck(),false,3,3,
                prints(createView(model).toString()),
                inputs("q\n"),
                prints(QUIT_MESSAGE),
                prints(createView(model).toString()));
    }

    @Test
    public void testUnexpectedInputs() {
        PyramidSolitaireModel<Card> model = createModel();
        model.startGame(completeDeck(),false,3,3);
        testPlayGame(createModel(),completeDeck(),false,3,3,
                prints(createView(model).toString()),
                inputs("sa\n"),
                prints(UNEXPECTED_INPUT + "\"sa\".\n"),
                inputs("12\n"),
                prints(UNEXPECTED_INPUT + "\"12\".\n"),
                inputs("u\n"),
                prints(UNEXPECTED_INPUT + "\"u\".\n"),
                inputs(";lkjsdlkajsd;lkja\n"),
                prints(UNEXPECTED_INPUT + "\";lkjsdlkajsd;lkja\".\n"),
                inputs("''''\n"),
                prints(UNEXPECTED_INPUT + "\"''''\".\n"),
                inputs("quit\n"),
                prints(UNEXPECTED_INPUT + "\"quit\".\n"),
                inputs("remove 123 5\n"),
                prints(UNEXPECTED_INPUT + "\"remove\".\n"),
                prints(UNEXPECTED_INPUT + "\"123\".\n"),
                prints(UNEXPECTED_INPUT + "\"5\".\n"),
                inputs("q\n"),
                prints(QUIT_MESSAGE),
                prints(createView(model).toString()));
    }

    @Test
    public void testInvalidMoveCardsCannotBeMatched() {
        PyramidSolitaireModel<Card> model = createModel();
        model.startGame(completeDeck(),false,3,3);
        testPlayGame(createModel(),completeDeck(),false,3,3,
                prints(createView(model).toString()),
                inputs(rm2(3,1,3,2)),
                prints(INVALID_MOVE + "Cards cannot be matched.\n"),
                inputs("q\n"),
                prints(QUIT_MESSAGE),
                prints(createView(model).toString()));
    }

    @Test
    public void testRm2BadInputs() {
        PyramidSolitaireModel<Card> model = createModel();
        model.startGame(completeDeck(),false,3,3);
        testPlayGame(createModel(),completeDeck(),false,3,3,
                prints(createView(model).toString()),
                inputs("rm2\n"),
                inputs("3\n"),
                inputs("lazlo\n"),
                prints(UNEXPECTED_INPUT + "\"lazlo\".\n"),
                inputs("1 3\n"),
                inputs("2\n"),
                prints(INVALID_MOVE + "Cards cannot be matched.\n"),
                inputs("q\n"),
                prints(QUIT_MESSAGE),
                prints(createView(model).toString()));
    }

    @Test
    public void testRm2OutOfIndexCards() {
        PyramidSolitaireModel<Card> model = createModel();
        model.startGame(completeDeck(),false,3,3);
        testPlayGame(createModel(),completeDeck(),false,3,3,
                prints(createView(model).toString()),
                inputs(rm2(4,1,3,2)),
                prints(INVALID_MOVE + "Invalid row index: 4.\n"),
                inputs(rm2(3,6,3,2)),
                prints(INVALID_MOVE + "Invalid card index: 6.\n"),
                inputs("q\n"),
                prints(QUIT_MESSAGE),
                prints(createView(model).toString()));
    }

    @Test
    public void testRmwdBadInputs() {
        PyramidSolitaireModel<Card> model = createModel();
        model.startGame(completeDeck(),false,3,3);
        testPlayGame(createModel(),completeDeck(),false,3,3,
                prints(createView(model).toString()),
                inputs("rmwd\n"),
                inputs("2\n"),
                inputs("row 3 card 2\n"),
                prints(UNEXPECTED_INPUT + "\"row\".\n"),
                prints(UNEXPECTED_INPUT + "\"card\".\n"),
                prints(INVALID_MOVE + "Cards cannot be matched.\n"),
                inputs("q\n"),
                prints(QUIT_MESSAGE),
                prints(createView(model).toString()));
    }

    @Test
    public void testRmwdOutOfIndexDrawCard() {
        PyramidSolitaireModel<Card> model = createModel();
        model.startGame(completeDeck(),false,3,3);
        testPlayGame(createModel(),completeDeck(),false,3,3,
                prints(createView(model).toString()),
                inputs(rmwd(4,3,2)),
                prints(INVALID_MOVE + "Invalid draw index: 4.\n"),
                inputs("q\n"),
                prints(QUIT_MESSAGE),
                prints(createView(model).toString()));
    }

//    FIXME: Hard test, because when stock is empty game over is most likely, we cannot discard draw after game over
//    @Test
//    public void testDdWhenOutOfStock() {
//        final int numRows = MAX_NUM_RAW;
//        final int numDraw = Deck.SIZE - getNumPyramidCards(numRows);
//        PyramidSolitaireModel<Card> model = createModel();
//        model.startGame(completeDeck(),false,numRows,numDraw);
//        testPlayGame(createModel(),completeDeck(),false,numRows,numDraw,
//                prints(createView(model).toString()),
//                inputs(dd(1)),
//                prints(INVALID_MOVE + "Cannot discard draw, stock is empty.\n"),
//                inputs("q\n"),
//                prints(QUIT_MESSAGE),
//                prints(createView(model).toString()));
//    }

    @Test
    public void testQuitAfterBadInputs() {
        PyramidSolitaireModel<Card> model = createModel();
        model.startGame(completeDeck(),false,3,3);
        testPlayGame(createModel(),completeDeck(),false,3,3,
                prints(createView(model).toString()),
                inputs("rm2\n"),
                inputs("3\n"),
                inputs("lazlo\n"),
                prints(UNEXPECTED_INPUT + "\"lazlo\".\n"),
                inputs("q\n"),
                prints(QUIT_MESSAGE),
                prints(createView(model).toString()));
    }

    //    test harness
    public void testControllerModelInteraction(Interaction... interactions) {
        final List<Card> deck = completeDeck();
        final boolean shuffle = false;
        final int numRows = 3;
        final int numDraw = 5;

        StringBuilder fakeUserInput = new StringBuilder(String.format("startGame %s %b %d %d\n", deck, shuffle, numRows, numDraw));
        StringBuilder expectedOutput = new StringBuilder();

        for (Interaction interaction : interactions) {
            interaction.apply(fakeUserInput, expectedOutput);
        }

        StringReader input = new StringReader(fakeUserInput.toString());
        StringBuilder actualOutput = new StringBuilder();

        MockModel mockModel = new MockModel();
        PyramidSolitaireController controller = createController(input, actualOutput);
        controller.playGame(mockModel, deck, shuffle, numRows, numDraw);

        mockModel.log.append("q\n");
        assertEquals(fakeUserInput.toString(), mockModel.log.toString());
    }

    public void testPlayGame(PyramidSolitaireModel<Card> model, List<Card> deck,
                             boolean shuffle, int numRows, int numDraw, Interaction... interactions) {
        StringBuilder fakeUserInput = new StringBuilder();
        StringBuilder expectedOutput = new StringBuilder();

        for (Interaction interaction : interactions) {
            interaction.apply(fakeUserInput, expectedOutput);
        }

        StringReader input = new StringReader(fakeUserInput.toString());
        StringBuilder actualOutput = new StringBuilder();

        PyramidSolitaireController controller = createController(input, actualOutput);
        controller.playGame(model, deck, shuffle, numRows, numDraw);

        assertEquals(expectedOutput.toString(), actualOutput.toString());
    }

    public static String rm1(int row, int card) {
        return String.format("rm1 %d %d\n", row, card);
    }

    public static String rm2(int row1, int card1, int row2, int card2) {
        return String.format("rm2 %d %d %d %d\n", row1, card1, row2, card2);
    }

    public static String rmwd(int drawIndex, int row, int card) {
        return String.format("rmwd %d %d %d\n", drawIndex, row, card);
    }

    public static String dd(int drawIndex) {
        return String.format("dd %d\n", drawIndex);
    }

    /**
     * An interaction with the user consists of some input to send the program
     * and some output to expect.  We represent it as an object that takes in two
     * StringBuilders and produces the intended effects on them
     */
    public interface Interaction {
        void apply(StringBuilder in, StringBuilder out);
    }

    public static Interaction inputs(String in) {
        return (input, output) -> {
            input.append(in);
        };
    }

    public static Interaction prints(String... lines) {
        return (input, output) -> {
            for (String line : lines) {
                output.append(line);
            }
        };
    }

    public PyramidSolitaireModel<Card> createModel() {
        return new BasicPyramidSolitaire();
    }

    public PyramidSolitaireTextualView createView(PyramidSolitaireModel<Card> model) {
        return new PyramidSolitaireTextualView(model);
    }

    protected abstract PyramidSolitaireController createController(Readable rd, Appendable ap);

    public static final class PyramidSolitaireTextualControllerTest extends PyramidSolitaireControllerTest {
        @Override
        protected PyramidSolitaireController createController(Readable rd, Appendable ap) {
            return new PyramidSolitaireTextualController(rd, ap);
        }
    }

    public static final class MockModel implements PyramidSolitaireModel<Card> {
        public final StringBuilder log;

        public MockModel() {
            log = new StringBuilder();
        }

        @Override
        public List<Card> getDeck() {
            return new ArrayList<>();
        }

        @Override
        public void startGame(List<Card> deck, boolean shuffle, int numRows, int numDraw) {
            log.append(String.format("startGame %s %b %d %d\n", deck, shuffle, numRows, numDraw));
        }

        @Override
        public void remove(int row1, int card1, int row2, int card2) throws IllegalStateException {
            log.append(rm2(row1 + 1, card1 + 1, row2 + 1, card2 + 1));
        }

        @Override
        public void remove(int row, int card) throws IllegalStateException {
            log.append(rm1(row + 1, card + 1));
        }

        @Override
        public void removeUsingDraw(int drawIndex, int row, int card) throws IllegalStateException {
            log.append(rmwd(drawIndex + 1, row + 1, card + 1));
        }

        @Override
        public void discardDraw(int drawIndex) throws IllegalStateException {
            log.append(dd(drawIndex + 1));
        }

        @Override
        public int getNumRows() {
            return 0;
        }

        @Override
        public int getNumDraw() {
            return 0;
        }

        @Override
        public int getRowWidth(int row) {
            return 0;
        }

        @Override
        public boolean isGameOver() throws IllegalStateException {
            return false;
        }

        @Override
        public int getScore() throws IllegalStateException {
            return 0;
        }

        @Override
        public Card getCardAt(int row, int card) throws IllegalStateException {
            return null;
        }

        @Override
        public List<Card> getDrawCards() throws IllegalStateException {
            return new ArrayList<>();
        }
    }
}
