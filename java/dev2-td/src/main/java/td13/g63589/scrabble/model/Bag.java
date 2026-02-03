package td13.g63589.scrabble.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * A bag contains letters.
 * Letters given to a player will be taken from that bag.
 */
public class Bag {

    private final List<Letter> letters;

    /**
     * Construct a bag suitable for the French version of the game.
     * It contains the right number of each letter with the right values.
     */
    public Bag() {
        // Il y aurait de nombreuses façon d'écrire ce code pour éviter les redites.
        // En voici une.
        letters = new ArrayList<>();
        add(9, 'A', 1);
        add(2, 'B', 3);
        add(2, 'C', 3);
        add(3, 'D', 2);
        add(16, 'E', 1);
        add(2, 'F', 4);
        add(2, 'G', 2);
        add(2, 'H', 4);
        add(8, 'I', 1);
        add(1, 'J', 8);
        add(1, 'K', 10);
        add(5, 'L', 1);
        add(3, 'M', 2);
        add(6, 'N', 1);
        add(6, 'O', 1);
        add(2, 'P', 3);
        add(1, 'Q', 8);
        add(6, 'R', 1);
        add(6, 'S', 1);
        add(6, 'T', 1);
        add(6, 'U', 1);
        add(2, 'V', 4);
        add(1, 'W', 10);
        add(1, 'X', 10);
        add(1, 'Y', 10);
        add(1, 'Z', 10);
        // On décide de mélanger à la construction ce qui facilite la tâche de draw()
        // qui peut se contenter de prendre les lettres dans l'ordre.
        // Alternativement, on ne mélange pas ici, mais alors draw() doit choisir une lettre au hasard.
        Collections.shuffle(letters);
    }

    /**
     * Add multiple times the given letter of the given value.
     *
     * @param count  the number of occurrences of the letter
     * @param letter the letter
     * @param value  it's value
     */
    private void add(int count, char letter, int value) {
        for (int i = 0; i < count; i++) {
            letters.add(new Letter(letter, value));
        }
    }

    /**
     * Remove and return a random letter from the bag.
     *
     * @return the chosen letter
     * @throws IllegalArgumentException is there are less than n letters in the bag
     */
    public Letter draw() {
        if (letters.isEmpty()) {
            throw new IllegalArgumentException("Impossible de retirer 1 lettre; le sac est vide !");
        }
        return letters.remove(0);
    }

    /**
     * Remove and return multiple letters from the bag.
     *
     * @param n the number of letters to remove and return
     * @return the <code>n</code> chosen letters
     * @throws IllegalArgumentException is there are less than n letters in the bag
     */
    public List<Letter> draw(int n) {
        if (letters.size() < n) {
            throw new IllegalArgumentException("Impossible de retirer " + n + " lettres; il n'en reste que " + letters.size());
        }
        List<Letter> drawn = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            drawn.add(this.draw());
        }
        return drawn;
    }
}
