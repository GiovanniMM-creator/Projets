package td10;

import java.util.ArrayList;
import java.util.List;

public class PetStore {
    List<Animal> animals;

    public PetStore(List<Animal> animals) {
        this.animals = animals;
    }

    public PetStore() {
        this.animals = new ArrayList<>();
    }

    public List<Animal> getAnimals() {
        return animals;
    }

    public void addAnimal(Animal animal) {
        this.animals.add(animal);
    }

    public void removeAnimal(Animal animal) {
        this.animals.remove(animal);
    }

    public String toString() {
        return "PetStore: " + animals;
    }

    public void makeNoise() {
        for (Animal animal : animals) {
            System.out.println(animal.sound());
        }
    }

    public List<Dog> allDog() {
        List<Dog> dogs = new ArrayList<>();
        for (Animal animal : animals) {
            if (animal instanceof Dog) {
                dogs.add((Dog) animal);
            }
        }
        return dogs;
    }

    public List<Cat> allCat() {
        List<Cat> cats = new ArrayList<>();
        for (Animal animal : animals) {
            if (animal instanceof Cat) {
                cats.add((Cat) animal);
            }
        }
        return cats;
    }
}
