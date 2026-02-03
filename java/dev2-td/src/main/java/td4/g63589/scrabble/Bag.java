package td4.g63589.scrabble;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Bag {
    private final List<Letter> letters;
    /**
     *Initialise la liste de lettres avec l'alphabet de A à Z
     */
    public Bag() {
        this.letters = new ArrayList<>();

        for (char c = 'A'; c <= 'Z'; c++) {
            letters.add(new Letter(c));
        }
    }

    /**
     * Tire une seule lettre au hasard du sac de lettres.
     * @return La lettre tirée au hasard.
     */
    public Letter draw() {
        Random rand = new Random();
        int index = rand.nextInt(letters.size());
        return letters.get(index);
    }

    /**
     * Tire n lettres au hasard du sac de lettres.
     * @param n Le nombre de lettres à tirer.
     * @return Une liste contenant les n lettres tirées au hasard.
     * @throws IllegalArgumentException Si le nombre de lettres à tirer est négatif.
     */
    public List<Letter> draw(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Le nombre de lettres à tirer ne peut pas être négatif.");
        }
        List<Letter> drawnLetters = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            drawnLetters.add(draw());  // Utilisation de la méthode draw()
        }
        Collections.shuffle(drawnLetters);
        return drawnLetters;

    }
}
