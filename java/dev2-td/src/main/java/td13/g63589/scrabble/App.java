package td13.g63589.scrabble;

import td13.g63589.scrabble.controller.Controller;
import td13.g63589.scrabble.model.*;
import td13.g63589.scrabble.view.View;

/**
 * Main class for the game.
 */
public class App {

    /**
     * Main method. It initializes and starts the game.
     *
     * @param args unused
     */
    public static void main(String[] args) {
        System.out.println( "SCRABBLE" );
        Model model = new Model();
        View view = new View(model);
        Controller controller = new Controller(model, view);
        controller.run();
    }
}
