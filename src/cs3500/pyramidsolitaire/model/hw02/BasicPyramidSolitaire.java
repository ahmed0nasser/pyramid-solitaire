package cs3500.pyramidsolitaire.model.hw02;

import java.util.*;

public class BasicPyramidSolitaire implements PyramidSolitaireModel<Card> {
    private enum GameStatus {
        NotStarted, Playing, GameOver
    }

    private int score;
    private int numDraw;
    private List<Card> deck;
    private List<List<Card>> pyramid;
    private List<Card> draw;
    private List<Card> stock;
    private Set<Position> exposed;
    private List<Card> waste;
    private Set<Move> possibleMoves;
    private GameStatus status;

    public BasicPyramidSolitaire() {
        status = GameStatus.NotStarted;
    }

    public List<Card> getDeck() {
        return deck;
    }

    public void startGame(List<Card> deck, boolean shuffle, int numRows, int numDraw) {
//        Input Validation
        assertValidDeck(deck);
        assertValidNumRow(numRows);
        final int maxDrawNum = getNumCardsAfterDealing(numRows);
        if (numDraw <= 0 || numDraw > maxDrawNum) {
            throw new IllegalArgumentException("Invalid numDraw");
        }

//      Initialization
        this.numDraw = numDraw;
        this.pyramid = new ArrayList<>(numRows);
        for (int r = 0; r < numRows; r++) {
            this.pyramid.add(new ArrayList<>());
        }
        this.draw = new ArrayList<>(numDraw);
        this.stock = new ArrayList<>();
        this.waste = new ArrayList<>();
        this.exposed = new HashSet<>();
        this.possibleMoves = new HashSet<>();
        this.status = GameStatus.Playing;

//      Setting everything up
        this.deck = new ArrayList<>(List.copyOf(deck));
        if (shuffle) shuffle();
        deal();
        initializeExposed();
        initializePossibleMoves();
        updateScore();
        updateGameStatus();
    }

    protected void assertValidNumRow(int numRows) {
        if (numRows <= 0 || numRows > Deck.MAX_NUM_RAWS) {
            throw new IllegalArgumentException("Invalid numRows");
        }
    }

    public void remove(int row1, int card1, int row2, int card2) throws IllegalStateException {
        Position pos1 = new Position(row1, card1), pos2 = new Position(row2, card2);
        assertPlayingStatus();
        assertValidPosition(pos1);
        assertValidPosition(pos2);
        Card c1 = getCardAt(row1, card1), c2 = getCardAt(row2, card2);
        if (c1 == null || c2 == null) {
            throw new IllegalArgumentException("Cannot remove empty card(s)");
        }
        assertValidMove(new Move(pos1, pos2));
//        Dispose cards
        dispose(pos1);
        dispose(pos2);
//        Decrease score
        score -= c1.getValue() + c2.getValue();
//        update exposed cards
        updateExposedAndPossibleMovesAt(pos1);
        updateExposedAndPossibleMovesAt(pos2);
        updateGameStatus();
    }

    public void remove(int row, int card) throws IllegalStateException {
        Position pos = new Position(row, card);
        assertPlayingStatus();
        assertValidPosition(pos);
        Card c = getCardAt(row, card);
        if (c == null) {
            throw new IllegalArgumentException("Cannot remove empty card");
        }
        assertValidMove(new Move(pos, null));
//        Dispose cards
        dispose(pos);
//        Decrease score
        score -= c.getValue();
//        update exposed cards
        updateExposedAndPossibleMovesAt(pos);
        updateGameStatus();
    }

    public void removeUsingDraw(int drawIndex, int row, int card) throws IllegalStateException {
        Position pos1 = new Position(getNumRows(), drawIndex), pos2 = new Position(row, card);
        assertPlayingStatus();
        assertValidPosition(pos2);
        assertValidDrawIndex(drawIndex);
        Card c1 = getCardAt(row, card);
        if (c1 == null) {
            throw new IllegalArgumentException("Cannot remove empty card");
        }
        assertValidMove(new Move(pos1, pos2));
//        Dispose cards
        dispose(pos2);
        dispose(drawIndex);
//        Decrease score, pyramid card only
        score -= c1.getValue();
//        update exposed cards
        updateExposedAndPossibleMovesAt(pos2);
        updateGameStatus();
    }

    public void discardDraw(int drawIndex) throws IllegalStateException {
        assertPlayingStatus();
        assertValidDrawIndex(drawIndex);
        if (stock.isEmpty()) {
            throw new IllegalArgumentException("Cannot discard draw, stock is empty");
        }
        dispose(drawIndex);
        updateGameStatus();
    }

    public int getNumRows() {
        return status == GameStatus.NotStarted ? -1 : pyramid.size();
    }

    public int getNumDraw() {
        return status == GameStatus.NotStarted ? -1 : numDraw;
    }

    public int getRowWidth(int row) {
        assertPlayingStatus();
        if (row < 0 || row >= getNumRows()) {
            throw new IllegalArgumentException("Invalid row");
        }
        return row + 1;
    }

    public boolean isGameOver() throws IllegalStateException {
        assertPlayingStatus();
        return status == GameStatus.GameOver;
    }

    public int getScore() throws IllegalStateException {
        assertPlayingStatus();
        return score;
    }

    public Card getCardAt(int row, int card) throws IllegalStateException {
        assertPlayingStatus();
        assertValidPosition(new Position(row, card));
        return pyramid.get(row).get(card);
    }

    public List<Card> getDrawCards() throws IllegalStateException {
        assertPlayingStatus();
        return List.copyOf(draw);
    }

    /**
     * Shuffle cards of the deck randomly
     */
    private void shuffle() {
        Collections.shuffle(deck);
    }

    /**
     * Deal the instance deck on pyramid solitaire, draw cards then the rest for the stock
     */
    private void deal() {
        int i = 0;
//       pyramid cards
        for (int r = 0; r < getNumRows(); r++) {
            for (int c = 0; c < getRowWidth(r); c++) {
                pyramid.get(r).add(deck.get(i));
                i++;
            }
        }
//        draw cards
        for (int d = 0; d < getNumDraw(); d++) {
            draw.add(deck.get(i));
            i++;
        }
//        rest for stock
        final int numStock = getNumCardsAfterDealing(getNumRows()) - getNumDraw();
        for (int s = 0; s < numStock; s++) {
            stock.add(deck.get(i));
            i++;
        }
    }

    /**
     * Calculate current score of the pyramid solitaire, store it in the field score
     */
    private void updateScore() {
        score = 0;
        for (List<Card> row : pyramid) {
            for (Card card : row) {
                if (card != null)
                    score += card.getValue();
            }
        }
    }

    /**
     * Assume game status is playing,
     * Check whether the game is over,
     * Game is over when player wins, or there in no possible moves and stock is empty
     */
    private void updateGameStatus() {
        if (isPlayerWon() || (possibleMoves.isEmpty() && stock.isEmpty())) {
            status = GameStatus.GameOver;
        }
    }

    /**
     * Update exposed cards after remove the card with {@code pos}, and hence {@code possibleMoves}
     */
    protected void updateExposedAndPossibleMovesAt(Position pos) {
        final int aboveRow = pos.row() - 1;
        if (aboveRow < 0) return;

        final int prevCard = pos.card() - 1;
        if (prevCard >= 0 && getCardAt(pos.row(), prevCard) == null) {
            Position newExposedPos = new Position(aboveRow, prevCard);
            exposed.add(newExposedPos);
            updatePossibleMovesAfterExpose(newExposedPos);
        }
        final int nextCard = pos.card() + 1;
        if (nextCard < getRowWidth(pos.row()) && getCardAt(pos.row(), nextCard) == null) {
            Position newExposedPos = new Position(aboveRow, pos.card());
            exposed.add(newExposedPos);
            updatePossibleMovesAfterExpose(newExposedPos);
        }
    }

    /**
     * Expose cards in the last raw of the pyramid, and also expose draw cards
     */
    private void initializeExposed() {
        final int finalRow = getNumRows() - 1;
        for (int i = 0; i < getRowWidth(finalRow); i++) {
            exposed.add(new Position(finalRow, i));
        }
    }

    /**
     * Checks if all the cards in the pyramid were removed
     *
     * @return true is the player won
     */
    private boolean isPlayerWon() {
        for (List<Card> row : pyramid) {
            for (Card card : row) {
                if (card != null) return false;
            }
        }
        return true;
    }

    /**
     * Checks whether matching the given cards {@code c1} and {@code c2} is valid move,
     * Move is valid if and only if the sum of cards' values equals to 13
     *
     * @return true if the move is valid
     */
    protected boolean matched(Card c1, Card c2) {
        return (c1 == null ? 0 : c1.getValue()) + (c2 == null ? 0 : c2.getValue()) == 13;
    }

    /**
     * Disposes card at {@code pos} position by setting it to null in pyramid and moving to waste
     */
    private void dispose(Position pos) {
        assert pyramid.get(pos.row()).get(pos.card()) != null;
        updatePossibleMovesAfterRemove(pos);
        waste.add(pyramid.get(pos.row()).get(pos.card()));
        pyramid.get(pos.row()).set(pos.card(), null);
    }

    private void dispose(int drawIndex) {
        updatePossibleMovesAfterRemove(new Position(getNumRows(), drawIndex));
        waste.add(draw.get(drawIndex));
        if (stock.isEmpty()) {
            draw.remove(drawIndex);
        } else {
            draw.set(drawIndex, stock.removeFirst());
            updatePossibleMovesForDrawIndex(drawIndex);
        }
    }

    //    Asserts
    protected void assertPlayingStatus() {
        if (status == GameStatus.NotStarted) {
            throw new IllegalStateException("Game has not been started yet");
        }
    }

    protected void assertValidRow(int row) {
        if (row < 0 || row >= getNumRows()) {
            throw new IllegalArgumentException("Invalid row index: "+(row+1));
        }
    }

    /**
     * Assert that there is an existing card in this position
     */
    private void assertValidPosition(Position pos) {
        assertValidRow(pos.row());
        if (pos.card() < 0 || pos.card() >= pyramid.get(pos.row()).size()) {
            throw new IllegalArgumentException("Invalid card index: " + (pos.card()+1));
        }
    }

    /**
     * Assert that given drawIndex is valid
     */
    private void assertValidDrawIndex(int drawIndex) {
        if (drawIndex < 0 || drawIndex >= draw.size())
            throw new IllegalArgumentException("Invalid draw index: "+ (drawIndex+1));
    }

    protected void assertValidDeck(List<Card> deck) {
        if (!Deck.isValidDeck(deck)) {
            throw new IllegalArgumentException("Invalid deck");
        }
    }

    private void assertValidMove(Move move) {
        if (possibleMoves.contains(move)) return;
        boolean isPos1Draw = move.pos1().row() == getNumRows();
        if (move.pos1().row() != getNumRows() && !exposed.contains(move.pos1())) {
            throw new IllegalArgumentException(String.format("Card at %d,%d is not exposed", move.pos1().row()+1, move.pos1().card()+1));
        } else if (move.pos2() != null && !exposed.contains(move.pos2())) {
            throw new IllegalArgumentException(String.format("Card at %d,%d is not exposed", move.pos2().row()+1, move.pos2().card()+1));
        }
        Card c1 = getCardAtPos(move.pos1());
        Card c2 = getCardAtPos(move.pos2());
        if (!matched(c1, c2)) {  // cards are exposed but cannot be matched
            throw new IllegalArgumentException(move.pos2() == null ? "Cannot remove single non-King card" : "Cards cannot be matched");
        }
    }

    protected void addPossibleMove(Move move) {
        possibleMoves.add(move);
    }

    private void initializePossibleMoves() {
        for (Position pos : exposed) {
            updatePossibleMovesAfterExpose(pos);
        }
    }

    private void updatePossibleMovesAfterExpose(Position exposedCardPos) {
        Card exposedCard = getCardAtPos(exposedCardPos);
        // Add new moves involving the newly exposed card
        if (matched(exposedCard, null)) {
            addPossibleMove(new Move(exposedCardPos, null)); // Single-card move (King)
        } else {
            updatePossibleMovesForPosition(exposedCardPos);
            for (int i = 0; i < draw.size(); i++) {
                updatePossibleMovesForDrawIndex(i);
            }
        }
    }

    private void updatePossibleMovesForDrawIndex(int drawIndex) {
        updatePossibleMovesForPosition(new Position(getNumRows(), drawIndex));
    }

    private void updatePossibleMovesForPosition(Position pos) {
        Card card = getCardAtPos(pos);
        for (Position exposedPos : exposed) {
            Card exposedCard = getCardAt(exposedPos.row(), exposedPos.card());
            if (matched(card, exposedCard)) {
                addPossibleMove(new Move(new Position(pos.row(), pos.card()), exposedPos));
            }
        }
    }

    private void updatePossibleMovesAfterRemove(Position removedCardPos) {
        // Remove all moves involving the removed card
        possibleMoves.removeIf(move -> move.pos1().equals(removedCardPos) || (move.pos2() != null && move.pos2().equals(removedCardPos)));
    }

    protected int getNumCardsAfterDealing(int numRows) {
        return Deck.SIZE - Deck.getNumPyramidCards(numRows);
    }

    private Card getCardAtPos(Position pos) {
        if (pos == null) return null;
        return pos.row() == getNumRows()? draw.get(pos.card()) : getCardAt(pos.row(), pos.card());
    }
}
