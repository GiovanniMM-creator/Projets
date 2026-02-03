package td13.g63589.scrabble.controller;

import td13.g63589.scrabble.model.Direction;
import td13.g63589.scrabble.model.Model;
import td13.g63589.scrabble.view.View;

import java.util.Scanner;

public class Controller {

    private Model model;
    private View view;

    public Controller(Model model, View view) {
        this.model = model;
        this.view = view;
    }

    /**
     * Run the game with only one player.
     * It interacts with the player by reading the standard input and writing on the standard output.
     * To play the player must enter
     * <ul>
     *     <li>set [row] [col] [direction] [letter 1 pos] [letter 2 pos]...
     *     where direction is h or v and letter positions are their positions on the rack (from 0)</li>
     *     <li>quit: to quit the game</li>
     * </ul>
     * A word must be present in the dictionary to be accepted.
     */
    public void run() {
        final Scanner IN = new Scanner(System.in);
        boolean quit = false;
        while (!quit) {
            view.displayBoard();
            view.displayRack();
            System.out.println("Entrez votre commande");
            String input = IN.nextLine();
            String[] elements = input.split("\\s+");
            String command = elements[0];
            if (command.equals("quit")) {
                quit = true;
            } else if (command.equals("set")) {
                if (elements.length < 5) {
                    System.out.println("Commande set incomplète !");
                    help();
                } else {
                    int row = Integer.parseInt(elements[1]);
                    int col = Integer.parseInt(elements[2]);
                    Direction d = toDirection(elements[3]);
                    int[] indexes = new int[elements.length - 4];
                    for (int i = 0; i < indexes.length; i++) {
                        indexes[i] = Integer.parseInt(elements[i + 4]);
                    }
                    try {
                        model.setLetters(row, col, d, indexes);
                    } catch (IllegalArgumentException ex) {
                        System.out.println("Problème: " + ex.getMessage());
                    }
                    view.displayScore();
                }
            } else {
                System.out.println("Commande incomprise");
            }
        }
    }

    private Direction toDirection(String input) {
        if (input.equals("h")) {
            return Direction.HORIZONTAL;
        } else {
            return Direction.VERTICAL;
        }
    }

    private void help() {
        System.out.println();
    }
}
