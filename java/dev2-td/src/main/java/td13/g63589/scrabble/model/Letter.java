package td13.g63589.scrabble.model;

/**
 * A tile used in the game Scrabble.
 * It has a letter and a value for that letter used to compute the score.
 */
public class Letter {

    private final char letter;
    private final int value;

    /**
     * Construct a letter/tile.
     *
     * @param letter the letter
     * @param value  its value
     */
    public Letter(char letter, int value) {
        this.letter = letter;
        this.value = value;
    }

    /**
     * Get the letter.
     *
     * @return the letter
     */
    public char getLetter() {
        return letter;
    }

    /**
     * Get the value.
     *
     * @return the value
     */
    public int getValue() {
        return value;
    }

    /**
     * A textual representation of the letter.
     *
     * @return a textual representation of the letter
     */
    @Override
    public String toString() {
        return "" + this.letter;
    }
}
