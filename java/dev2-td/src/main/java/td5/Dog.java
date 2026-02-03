package td5;
import java.util.Random;
/**
 * Represents a dog inside the program
 * @author Giovanni
 */
public class Dog {
    String name;
    int weight; //poids en Kilos du chien
    boolean hungry = false;
    boolean injured = false;

    public Dog(String name, int wight) {
        this.name = name;
        this.weight = wight;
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

    public void isHungry(boolean hungry) {
        this.hungry = hungry;
    }
    void run(){
        if(this.hungry) {
            throw new IllegalStateException(this.name + " a faim !");
        }else if(this.injured){
            throw new IllegalStateException(this.name + " est blesse !");
            }else {
                System.out.println(this.name + " court comme un fou !");
                this.hungry = true;
                Random random = new Random();
                int chance = random.nextInt(5);
                if(chance == 0){
                    System.out.println(this.name + " s'est blessée");
                    this.injured = true;
                }
            }
        }
    void eat(){
        if(!this.hungry){
            throw new IllegalStateException(this.name + " n'a pas faim");
        }
        this.isHungry(false);
        this.injured = false;
    }
    void bark(int nbRepeat){
        if (nbRepeat < 0){
            throw new IllegalArgumentException("Attention nombre negative !");
        }
        for(int i = 0; i<nbRepeat; i++){
            bark();
        }
    }
    String sound(){
        if (this.weight < 10) {
            return "Yip yip";
        } else if (this.weight < 30) {
            return "Wouf";
        } else {
            return "WOUUUF";
        }
    }

    /**
     * Check if weight is between nb1 and nb2.
     * If nb1 > nb2, it checks is weigth is between nb2 and nb1.
     *
     * @param nb1 defines one end of the interval.
     * @param nb2 defines the other end of the interval.
     * @return true if dog's weight is between min(nb1,nb2) and max(nb2,nb1) (both included).
     */
    boolean isWeightBetween(int nb1, int nb2) {
        if (nb1 < 0 || nb2 < 0) {
            throw new IllegalArgumentException("Le poid doit pas etre negatif.");
        }
        if (nb1 >= nb2) {
            int t = nb1;
            nb1 = nb2;
            nb2 = t;
        }
        return (this.weight >= nb1 && nb2 >= this.weight);
    }

}

