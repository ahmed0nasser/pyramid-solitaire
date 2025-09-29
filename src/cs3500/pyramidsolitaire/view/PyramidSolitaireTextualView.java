package cs3500.pyramidsolitaire.view;

import cs3500.pyramidsolitaire.model.hw02.PyramidSolitaireModel;

import java.io.IOException;
import java.util.Objects;

public class PyramidSolitaireTextualView implements PyramidSolitaireView {
    protected final PyramidSolitaireModel<?> model;
    private Appendable out;

    public PyramidSolitaireTextualView(PyramidSolitaireModel<?> model) {
        this.model = model;
    }

    public PyramidSolitaireTextualView(PyramidSolitaireModel<?> model, Appendable out) {
        this.model = model;
        this.out = out;
    }

    /**
     * Append the current textual output of the game state to the Appendable out
     */
    @Override
    public void render() throws IOException {
        Objects.requireNonNull(out);
        out.append(toString());
    }

    @Override
    public String toString() {
        if (model.getNumRows() == -1) {  // game not started
            return "";
        } else if (model.getScore() == 0) {  // player wins
            return "You win!\n";
        } else if (model.isGameOver()) {  // no possible moves
            return "Game over. " + getScoreString();
        }
//            the pyramid
        StringBuilder sb = new StringBuilder();
        buildPyramid(sb);
//            draw cards
        sb.append("Draw: ");
        for (int i = 0; i < model.getDrawCards().size(); i++) {
            sb.append(model.getDrawCards().get(i)).append(' ');
        }
        eliminateTrailingSpaces(sb);
        sb.append('\n').append(getScoreString());
        return sb.toString();
    }

    private String getScoreString() {
        return "Score: " + model.getScore() + '\n';
    }

    private void buildPyramid(StringBuilder sb) {
        int sideSpaces = (model.getNumRows() - 1) * 2;
        for (int r = 0; r < model.getNumRows(); r++) {
            sb.append(" ".repeat(Math.max(0, sideSpaces)));  // prepend spaces
            for (int c = 0; c < model.getRowWidth(r); c++) {
                sb.append(model.getCardAt(r,c) == null? "   " : model.getCardAt(r,c));
                sb.append(inBetweenSpaces(r,c));
            }
            eliminateTrailingSpaces(sb);
            sb.append('\n');
            sideSpaces -= 2;
        }
    }

    private void eliminateTrailingSpaces(StringBuilder sb) {
        while (sb.charAt(sb.length() - 1) == ' ') {
            sb.deleteCharAt(sb.length() - 1);
        }
    }

    protected String inBetweenSpaces(int row, int card) {
        return " ";
    }
}
