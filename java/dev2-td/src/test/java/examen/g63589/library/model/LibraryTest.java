package examen.g63589.library.model;

import org.junit.jupiter.api.Test;

import java.sql.SQLOutput;

import static org.junit.jupiter.api.Assertions.*;

class LibraryTest {
    @Test
    void test_find() {
        Library library = new Library();
        library.add(new Book("livre1", new Person("Giovanni", Country.BE)));
        library.add(new Book("livre2", new Person("Giovanni", Country.FR)));
        library.add(new Book("book", new Person("Giovanni", Country.NL)));
        library.add(new Game("Jeu de Nim"));
        library.add(new Game("Super Livre Game")); // doit aussi matcher "livre"

        System.out.println(library.find("Livre")); // Doit afficher 3 éléments
    }

    @Test
    void test_borrow() {
        Library library = new Library();
        Borrowable book = new Book("livre1", new Person("Giovanni", Country.BE));
        Borrowable game = new Game("Jeu de Nim");

        library.add(book);
        library.add(game);

        library.borrow(book);
        library.borrow(game);

        assertThrows(IllegalStateException.class, () -> library.borrow(book));
        assertThrows(IllegalStateException.class, () -> library.borrow(game));
    }

    @Test
    void test_handback() {
        Library library = new Library();
        Borrowable book = new Book("livre1", new Person("Giovanni", Country.BE));
        Borrowable game = new Game("Jeu de Nim");

        library.add(book);
        library.add(game);

        // Aucun n’est encore emprunté
        assertThrows(IllegalStateException.class, () -> library.handback(book));
        assertThrows(IllegalStateException.class, () -> library.handback(game));

        // Maintenant on emprunte, puis on les rend
        library.borrow(book);
        library.borrow(game);
        library.handback(book);
        library.handback(game);

        // Après le rendu, ils sont à nouveau disponibles
        assertTrue(book.isAvailable());
        assertTrue(game.isAvailable());
    }
}