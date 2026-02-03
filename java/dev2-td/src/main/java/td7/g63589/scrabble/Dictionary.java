package td7.g63589.scrabble;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Dictionary {
    private List<String> words;

    public Dictionary() {
        this.words = new ArrayList<>();
        String filename = "ods6.txt";
        System.out.println("Chargement du dictionnaire depuis : " + filename);

        InputStream is = getClass().getClassLoader().getResourceAsStream(filename);
        if (is == null) {
            throw new RuntimeException("Fichier dictionnaire non trouvé: " + filename);
        }

        try (Scanner scan = new Scanner(is)) {
            while (scan.hasNext()) {
                words.add(scan.next().toUpperCase()); // Ajouter les mots en majuscules
            }
        }

        System.out.println("Dictionnaire chargé avec " + words.size() + " mots.");
    }

    public boolean contains(String word) {
        return words.contains(word.toUpperCase());
    }
}
