package td4.g63589.scrabble;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BoardTest {
    @Test
    void row_hors_limite() {
        Board board = new Board();
        Letter[] lettres = {new Letter('A')};
        assertThrows(IllegalArgumentException.class, () -> board.setLetters(16,4,Direction.HORIZONTAL,lettres));
    }
    @Test
    void col_hors_limite() {
        Board board = new Board();
        Letter[] lettres = {new Letter('A')};
        assertThrows(IllegalArgumentException.class, () -> board.setLetters(5,18,Direction.HORIZONTAL,lettres));
    }
    @Test
    void row_and_col_hors_limites() {
        Board board = new Board();
        Letter[] lettres = {new Letter('A')};
        assertThrows(IllegalArgumentException.class, () -> board.setLetters(16,18,Direction.HORIZONTAL,lettres));
    }
    @Test
    void place_horizontal_invalide() {
        Board board = new Board();
        Letter[] lettres = {new Letter('A'),new Letter('B')};
        board.setLetters(0,0,Direction.HORIZONTAL,lettres);
        assertThrows(IllegalArgumentException.class, () -> board.setLetters(0,0,Direction.HORIZONTAL,lettres));
    }
    @Test
    void place_vertical_invaalide() {
        Board board = new Board();
        Letter[] lettres = {new Letter('A'),new Letter('B')};
        board.setLetters(0,0,Direction.VERTICAL,lettres);
        assertThrows(IllegalArgumentException.class, () -> board.setLetters(0,0,Direction.VERTICAL,lettres));
    }
}