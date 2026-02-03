package examen.g63589.library.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Library {
    private List<Borrowable> books = new ArrayList<>();

    public void add(Borrowable b){
        this.books.add(b);
    }

    public void remove(Borrowable b){
        if (!books.contains(b)) {
            throw new IllegalArgumentException("Le livre n'est pas dans la bibliothèque.");
        }
        books.remove(b);
    }

    public List<Borrowable> getBooks() {
        return this.books;
    }

    public List<Borrowable> getAvailable(){
        List<Borrowable> books_available = new ArrayList<>();
        for (Borrowable book : this.books){
            if(book.isAvailable()){
                books_available.add(book);
            }
        }
        return books_available;
    }

    public Borrowable get(String title){
        for (Borrowable book : this.books){
            if(Objects.equals(book.getTitle(), title)){
                return book;
            }
        }
        return null;
    }

    public void borrow(Borrowable b) { //emprunté
        if (!this.books.contains(b)) {
            throw new IllegalArgumentException("Ce livre n'appartient pas à cette bibliothèque.");
        }
        int index = this.books.indexOf(b);
        Borrowable book = this.books.get(index);

        if (!book.isAvailable()) {
            throw new IllegalStateException("Ce livre est déjà emprunté.");
        }

        book.borrow();
    }
    public void handback(Borrowable b){//rendu
        if (!this.books.contains(b)) {
            throw new IllegalArgumentException("Ce livre n'appartient pas à cette bibliothèque.");
        }
        int index = books.indexOf(b);
        Borrowable book = books.get(index);

        if (book.isAvailable()) {
            throw new IllegalStateException("Ce livre n'a pas ete emprunté dans cette bibliothèque.");
        }

        book.handback();
    }

    public List<Borrowable> find(String search) {
        List<Borrowable> result = new ArrayList<>();

        for (Borrowable b : books) {
            if (b.getTitle().toLowerCase().contains(search.toLowerCase())) {
                result.add(b);
            }
        }
        return result;
    }

    @Override
    public String toString() {
        return "Library{" +
                "books=" + books +
                '}';
    }
}
