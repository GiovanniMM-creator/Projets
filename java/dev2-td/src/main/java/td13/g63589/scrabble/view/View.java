package td13.g63589.scrabble.view;

import td13.g63589.scrabble.model.Board;
import td13.g63589.scrabble.model.Letter;
import td13.g63589.scrabble.model.Model;

import java.util.List;

/**
 * A basic view for the game Scrabble.
 */
public class View {

    private Model model;

    /**
     * Construct a view for the given model.
     * @param model the Scrabble model to view.
     */
    public View(Model model) {
        this.model = model;
    }

    /**
     * Display the board.
     */
    public void displayBoard() {
        for (int i = 0; i < Board.BOARD_SIZE; i++) {
            System.out.println("+---".repeat(Board.BOARD_SIZE) + "+");
            for (int j = 0; j < Board.BOARD_SIZE; j++) {
                Letter letter = model.get(i, j);
                if (letter != null) {
                    System.out.print("| " + letter.getLetter() + " ");
                } else {
                    System.out.print("|   ");
                }
            }
            System.out.println("|");
        }
        System.out.println("+---".repeat(Board.BOARD_SIZE) + "+");
    }

    /**
     * Display the letters on a player's rack.
     */
    public void displayRack() {
        System.out.print("[");
        for (Letter l : model.getRack()) {
            System.out.print(l.getLetter());
        }
        System.out.println("]");
    }

    /**
     * Display the player's score.
     */
    public void displayScore() {
        System.out.println("Votre score: " + model.getScore());
    }
}
