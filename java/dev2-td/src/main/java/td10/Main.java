package td10;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Animal medor = new Dog("Medor", 60);
        Animal tardar = new Dog("Tardar", 60);
        Animal alonso = new Dog("Alonso", 60);

        Animal wilson = new Cat("Wilson", 22);
        Animal edison = new Cat("Edison", 22);
        Animal nestie = new Cat("Nestie", 22);

        PetStore petStore = new PetStore();

        petStore.addAnimal(medor);
        petStore.addAnimal(tardar);
        petStore.addAnimal(alonso);
        petStore.addAnimal(wilson);
        petStore.addAnimal(edison);
        petStore.addAnimal(nestie);

        System.out.println(petStore);
        petStore.makeNoise();

        System.out.println("Chiens dans l’animalerie : " + petStore.allDog());
        System.out.println("Chats dans l’animalerie : " + petStore.allCat());
    }
}
