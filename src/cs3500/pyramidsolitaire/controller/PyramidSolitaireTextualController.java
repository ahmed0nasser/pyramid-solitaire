package cs3500.pyramidsolitaire.controller;

import cs3500.pyramidsolitaire.model.hw02.Card;
import cs3500.pyramidsolitaire.model.hw02.PyramidSolitaireModel;
import cs3500.pyramidsolitaire.model.hw04.PyramidSolitaireCreator;
import cs3500.pyramidsolitaire.view.*;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class PyramidSolitaireTextualController implements PyramidSolitaireController {
    public static final String UNEXPECTED_INPUT = "Unexpected input: ";
    public static final String INVALID_MOVE = "Invalid move. Play again. ";
    public static final String QUIT_MESSAGE = "Game quit!\nState of game when quit:\n";


    private PyramidSolitaireModel<Card> model;
    private PyramidSolitaireView view;
    private final Scanner scan;
    private final Appendable out;
    private boolean playing;

    public PyramidSolitaireTextualController(Readable rd, Appendable ap) {
        this.scan = new Scanner(rd);
        this.out = ap;
        this.playing = false;
    }

    public PyramidSolitaireTextualController(Readable rd, Appendable ap, PyramidSolitaireView view) {
        this.scan = new Scanner(rd);
        this.out = ap;
        this.playing = false;
        this.view = view;
    }

    @Override
    public <K> void playGame(PyramidSolitaireModel<K> model, List<K> deck, boolean shuffle, int numRows, int numDraw) {
        if (model == null || deck == null) {
            throw new IllegalArgumentException();
        }
        try {
            this.model = (PyramidSolitaireModel<Card>) model;
            this.model.startGame((List<Card>) deck, shuffle, numRows, numDraw);
        } catch (Exception e) {
            throw new IllegalStateException();
        }
        try {
            if (view == null)
                this.view = new PyramidSolitaireTextualView(this.model, this.out);
            view.render();
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }
        playing = true;
        while (playing) {
            try {
                Command command = readCommand();
                command.execute();
                if (command.getSuccess()) view.render();
                playing &= !this.model.isGameOver(); // stop game loop after player quits or game over
            } catch (IOException e) {
                throw new IllegalStateException(e);
            }
        }
    }

    /**
     * Try to parse a command from scanner's readable stream
     *
     * @return read command from readable stream wrapped in command object
     */
    private Command readCommand() throws IOException {
        String token = scan.next();
        int[] args;
        return switch (token) {
            case "rm1" -> {
                args = readCommandArguments(2);
                yield playing ? new RemoveOneCommand(args) : new QuitCommand();
            }
            case "rm2" -> {
                args = readCommandArguments(4);
                yield playing ? new RemoveTwoCommand(args) : new QuitCommand();
            }
            case "rmwd" -> {
                args = readCommandArguments(3);
                yield playing ? new RemoveWithDrawCommand(args) : new QuitCommand();
            }
            case "dd" -> {
                args = readCommandArguments(1);
                yield playing ? new DiscardDrawCommand(args) : new QuitCommand();
            }
            case "q", "Q" -> new QuitCommand();
            default -> {
                out.append(UNEXPECTED_INPUT).append(String.format("\"%s\".\n", token));
                yield readCommand();
            }
        };
    }

    /**
     * Try to parse {@code numParams} number of integers from scanner's readable stream,
     * Can read quit command: {@code "q"} or {@code "Q"},
     * Never exits till reading all integers or reading quit command.
     * @param numParams number of integers to be read
     * @return read integers as integer array
     */
    private int[] readCommandArguments(int numParams) throws IOException {
        int[] args = new int[numParams];
        for (int i = 0; i < numParams; i++) {
            while (playing) {
                String token = scan.next();
                if (token.equals("q") || token.equals("Q")) {
                    playing = false;
                    return args;
                }
                try {
                    args[i] = Integer.parseInt(token) - 1;
                    break;
                } catch (NumberFormatException _) {
                    out.append(UNEXPECTED_INPUT).append(String.format("\"%s\".\n", token));
                }
            }
        }
        return args;
    }

    abstract class Command {
        boolean success = false;

        /**
         * Execute command
         */
        abstract void execute() throws IOException;

        /**
         * Checks if the command executed successfully or not
         *
         * @return true when commands executed successfully
         */
        boolean getSuccess() {
            return success;
        }

        void printInvalidMove(Exception e) throws IOException {
            out.append(INVALID_MOVE).append(e.getMessage()).append(".\n");
        }
    }

    private class RemoveOneCommand extends Command {
        private final int row, card;

        RemoveOneCommand(int[] args) {
            this.row = args[0];
            this.card = args[1];
            success = false;
        }

        @Override
        public void execute() throws IOException {
            try {
                model.remove(row, card);
                success = true;
            } catch (IllegalArgumentException e) {
                printInvalidMove(e);
            }
        }
    }

    private class RemoveTwoCommand extends Command {
        private final int row1, card1, row2, card2;

        RemoveTwoCommand(int[] args) {
            this.row1 = args[0];
            this.card1 = args[1];
            this.row2 = args[2];
            this.card2 = args[3];
            this.success = false;
        }

        @Override
        public void execute() throws IOException {
            try {
                model.remove(row1, card1, row2, card2);
                success = true;
            } catch (IllegalArgumentException e) {
                printInvalidMove(e);
            }
        }
    }

    private class RemoveWithDrawCommand extends Command {
        private final int drawIndex, row, card;

        RemoveWithDrawCommand(int[] args) {
            this.drawIndex = args[0];
            this.row = args[1];
            this.card = args[2];
            this.success = false;
        }

        @Override
        public void execute() throws IOException {
            try {
                model.removeUsingDraw(drawIndex, row, card);
                success = true;
            } catch (IllegalArgumentException e) {
                printInvalidMove(e);
            }
        }
    }

    private class DiscardDrawCommand extends Command {
        private final int drawIndex;

        DiscardDrawCommand(int[] args) {
            this.drawIndex = args[0];
            this.success = false;
        }

        @Override
        public void execute() throws IOException {
            try {
                model.discardDraw(drawIndex);
                success = true;
            } catch (IllegalArgumentException e) {
                printInvalidMove(e);
            }
        }
    }

    private class QuitCommand extends Command {
        @Override
        public void execute() throws IOException {
            try {
                if (!model.isGameOver()) out.append(QUIT_MESSAGE);  // print quit message for user-initiated quit
                playing = false;
                success = true;
            } catch (IllegalArgumentException e) {
                printInvalidMove(e);
            }
        }
    }
}
