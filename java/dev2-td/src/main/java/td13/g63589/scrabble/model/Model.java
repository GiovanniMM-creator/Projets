package td13.g63589.scrabble.model;

import java.util.Collections;
import java.util.List;

/**
 * The model facade for the Scrabble game.
 */
public class Model {

    private final Board board;
    private final Bag bag;
    private final Dictionary dictionary;
    private final List<Letter> rack;
    private int score;

    /**
     * Construct a model for the game.
     * An empty board is created, a full bag and a rack with initial letters.
     * The score of the player is set to 0.
     */
    public Model() {
        board = new Board();
        bag = new Bag();
        dictionary = new Dictionary();
        rack = bag.draw(8);
        score = 0;
    }

    /**
     * Get the current player's score.
     * @return the current player's score
     */
    public int getScore() {
        return score;
    }

    /**
     * Get a letter of the board
     * @param row the row of the letter on the board
     * @param col the column of the letter on the board
     * @return the letter at position (row,col) on the board
     */
    public Letter get(int row, int col) {
        return board.get(row,col);
    }

    /**
     * Return the player's rack.
     * @return a read-only version of the player's rack
     */
    public List<Letter> getRack() {
        return Collections.unmodifiableList(rack);
    }

    /**
     * Put a word at the given position on the board.
     * The score is updated and the rack is refilled.
     *
     * @param row     the row of the starting position of the word
     * @param col     the column of the starting position of the word
     * @param d       the direction of the word on the board
     * @param indexes indexes on the rack of the letters to put on the board
     * @throws IllegalArgumentException if row number is invalid (less than 0 or greater or equal than {@link Board#BOARD_SIZE})
     * @throws IllegalArgumentException if column number is invalid (less than 0 or greater or equal than {@link Board#BOARD_SIZE})
     * @throws IllegalArgumentException if the word doesn't fit on the board because it's too long.
     * @throws IllegalArgumentException if the word is not in the dictionary.
     * @throws IllegalStateException    if one of the positions where the letters go, already contains a letter.
     */
    public void setLetters(int row, int col, Direction d, int[] indexes) {
        Letter[] letters = toLetters(indexes);
        String word = toWord(letters);
        if (!dictionary.contains(word)) {
            throw new IllegalArgumentException(word + " is not in the dictionary");
        }
        board.setLetters(row, col, d, letters);
        rackRefill(indexes);
        addToScore(letters);
    }

    /**
     * Give the letters on the rack corresponding to the indexes.
     * @param indexes positions on the rack.
     * @return the letters from the rack at the given indexes.
     */
    private Letter[] toLetters(int[] indexes) {
        // L'utilisation d'un map stream().map() serait pertinent ici (cf. cours ?)
        Letter[] letters = new Letter[indexes.length];
        for (int i = 0; i < indexes.length; i++) {
            letters[i] = this.rack.get(indexes[i]);
        }
        return letters;
    }

    /**
     * Get the word formed by the given letters
     * @param letters the letters of the word
     * @return the word obtained by joining the letters.
     */
    private String toWord(Letter[] letters) {
        String word = "";
        for (var letter: letters) { // cf. cours pour l'usage du var
            word += letter.getLetter();
        }
        return word;
    }

    /**
     * Replace on the rack the letters at the given indexes.
     * @param indexes indexes of the letters to replace.
     */
    private void rackRefill(int[] indexes) {
        for (int pos: indexes) {
            rack.set(pos, bag.draw());
        }
    }

    /**
     * Update the score according to the values of the given letters.
     * @param letters letters used to update the score.
     */
    private void addToScore(Letter[] letters) {
        for(var letter: letters) {
            score += letter.getValue();
        }
    }
}
