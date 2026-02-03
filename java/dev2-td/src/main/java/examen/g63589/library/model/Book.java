package examen.g63589.library.model;

public class Book extends Borrowable{
    private Person author;

    public Book(String title, Person author) {
        super(title);
        this.author = author;
    }

    public Person getAuthor() {
        return author;
    }

    @Override
    public String toString() {
        return "Book{" +
                "title='" + getTitle() + '\'' +
                ", author=" + author +
                ", available=" + isAvailable() +
                '}';
    }
}
