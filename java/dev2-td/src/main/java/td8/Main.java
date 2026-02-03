package td8;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void feed (List<Dog> dogs, int minWeight) {
        for (Dog dog : dogs) {
            if (dog.getWeight() < minWeight) {
                dog.eat();
            }
        }
    }
    public static void main(String[] args) {
        List<Dog> dogs1 = new ArrayList<>();
// Construction de la liste dogs1 ici ...
        dogs1.add(new Dog("Médor", 5));
        dogs1.add(new Dog("Fido", 7));
        dogs1.add(new Dog("Rex", 10));
        dogs1.add(new Dog("Luna", 6));
        dogs1.add(new Dog("Bella", 8));
        dogs1.add(new Dog("Max", 12));
        dogs1.add(new Dog("Coco", 9));
// Construction de dogs2 ici ...
        feed(dogs1, 15);
    }
}
