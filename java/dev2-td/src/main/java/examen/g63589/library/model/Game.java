package examen.g63589.library.model;

public class Game extends Borrowable{

    public Game(String title) {
        super(title);
    }

    public void demo(){
        System.out.println("voici une démonstration du " + getTitle());
    }
}
