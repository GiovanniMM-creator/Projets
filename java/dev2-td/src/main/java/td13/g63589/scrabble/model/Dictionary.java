package td13.g63589.scrabble.model;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 * A dictionary of all valid words for the game.
 * Words are read from file ods6.txt.
 */
public class Dictionary {
    private static final String FILENAME = "ods6.txt";
    private List<String> words;

    /**
     * Construct a dictionary containing all valid words for the game.
     */
    public Dictionary() {
        this.words = new ArrayList<>();
        System.out.println("loading dictionary from file: " + FILENAME);
        InputStream is = getClass().getClassLoader()
                .getResourceAsStream(FILENAME);
        Scanner scan = new Scanner(is);
        while (scan.hasNext()) {
            words.add(scan.next()); // ajoute chacun des mots du fichier dans la liste.
        }
        System.out.println("dictionary loaded");
    }

    /**
     * Check if the given word is present in the dictionary.
     *
     * @param word the word to look in the dictionary
     * @return <code>true</code> if the word is in the dictionary
     */
    public boolean contains(String word) {
        return this.words.contains(word.toUpperCase());
    }
}