package td13.g63589.scrabble.model;

import td13.g63589.scrabble.model.Direction;
import td13.g63589.scrabble.model.Letter;

/**
 * A board of the game where the letters are placed.
 * Positions on the board will be designed by its row number (from 0 for the upper row)
 * and its column number (from 0 for the left column).
 * In this version all boards are 15 by 15.
 */
public class Board {

    /**
     * The size (number of rows and columns) of the board.
     */
    public static final int BOARD_SIZE = 15;

    private Letter[][] squares;

    /**
     * Construct a {@link #BOARD_SIZE} by {@link #BOARD_SIZE} empty board.
     */
    public Board() {
        this.squares = new Letter[BOARD_SIZE][BOARD_SIZE];
    }

    /**
     * Get the letter at the given position.
     *
     * @param row the row number of the position.
     * @param col the column number of the position.
     * @return the letter at that position (<code>null</code> if there is no letter at that position).
     * @throws IllegalArgumentException if row number is invalid (less than 0 or greater or equal than {@link #BOARD_SIZE}).
     * @throws IllegalArgumentException if column number is invalid (less than 0 or greater or equal than {@link #BOARD_SIZE}).
     */
    public Letter get(int row, int col) {
        if (row < 0 || row >= BOARD_SIZE) {
            throw new IllegalArgumentException("Invalid row: " + row);
        }
        if (col < 0 || col >= BOARD_SIZE) {
            throw new IllegalArgumentException("Invalid col: " + col);
        }
        return squares[row][col];
    }

    /**
     * Put a word at the given position on the board.
     *
     * @param row     the row of the starting position of the word
     * @param col     the column of the starting position of the word
     * @param d       the direction of the word on the board
     * @param letters the letters of the word to put on the board
     * @return the total value of the word.
     * @throws IllegalArgumentException if row number is invalid (less than 0 or greater or equal than {@link #BOARD_SIZE})
     * @throws IllegalArgumentException if column number is invalid (less than 0 or greater or equal than {@link #BOARD_SIZE})
     * @throws IllegalArgumentException if the word doesn't fit on the board because it's too long.
     * @throws IllegalStateException    if one of the positions where the letters go, already contains a letter.
     */
    public int setLetters(int row, int col, Direction d, Letter[] letters) {
        if (row < 0 || row >= BOARD_SIZE) {
            throw new IllegalArgumentException("Invalid row: " + row);
        }
        if (col < 0 || col >= BOARD_SIZE) {
            throw new IllegalArgumentException("Invalid col: " + col);
        }
        // Check if the word fits on the board.
        int end;
        if (d == Direction.HORIZONTAL) {
            end = col + letters.length - 1;
        } else {
            end = row + letters.length - 1;
        }
        if (end >= 15) {
            throw new IllegalArgumentException("Letters don't fit the board");
        }
        // Check if all the positions are free.
        Letter letter;
        for (int i = 0; i < letters.length; i++) {
            if (d == Direction.HORIZONTAL) {
                letter = get(row, col + i);
            } else {
                letter = get(row + i, col);
            }
            if (letter != null) {
                throw new IllegalStateException("A position is not free");
            }
        }
        // No problem detected. We can effectively put the letters on the board.
        int value = 0;
        for (int i = 0; i < letters.length; i++) {
            if (d == Direction.HORIZONTAL) {
                this.squares[row][col + i] = letters[i];
            } else {
                this.squares[row + i][col] = letters[i];
            }
            value += letters[i].getValue();
        }
        return value;
    }
}
