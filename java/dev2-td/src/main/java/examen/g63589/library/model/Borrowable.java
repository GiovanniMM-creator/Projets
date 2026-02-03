package examen.g63589.library.model;

public class Borrowable {
    private String title;
    private boolean available;

    public Borrowable(String title) {
        this.title = title;
        this.available = true;
    }

    public boolean isAvailable() {
        return available;
    }

    public String getTitle() {
        return title;
    }

    protected void borrow(){
        this.available = false;
    }

    protected void handback(){
        this.available = true;
    }
}

