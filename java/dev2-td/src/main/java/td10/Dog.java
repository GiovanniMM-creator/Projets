package td10;

/**
 * Represents a dog inside the program
 * @author Giovanni
 */
public class Dog extends Animal {

    public Dog(String name, int weight) {
        super(name, weight);
    }

    void bark(){
        /**
         * Tell the td1.Dog to bark
         */
        if (this.weight > 30){
            System.out.println(this.name + " a dit WOUUUF !");
        } else if (this.weight < 10) {
            System.out.println(this.name + " a dit Yip yip!");
        } else {
            System.out.println(this.name + " a dit Wouf !");
        }
    }

    void bark(int nbRepeat){
        if (nbRepeat < 0){
            throw new IllegalArgumentException("Attention nombre negative !");
        }
        for(int i = 0; i<nbRepeat; i++){
            bark();
        }
    }

    @Override
    public String toString() {
        return "Chien " + this.name + " : " + "poids = " + this.weight + "kg";
    }
}

