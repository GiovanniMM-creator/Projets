package td3;
import java.util.Random;
/**
 * Represents a dog inside the program
 * @author Giovanni
 */
public class Dog {
    String name;
    int wight; //poids en Kilos du chien
    boolean hungry = false;
    boolean injured = false;

    public Dog(String name, int wight) {
        this.name = name;
        this.wight = wight;
    }

    void bark(){
        /**
         * Tell the td1.Dog to bark
         */
        if (this.wight > 30){
            System.out.println(this.name + " a dit WOUUUF !");
        } else if (this.wight < 10) {
            System.out.println(this.name + " a dit Yip yip!");
        } else {
            System.out.println(this.name + " a dit Wouf !");
        }
    }

    public void isHungry(boolean hungry) {
        this.hungry = hungry;
    }
    void run(){
        if(this.hungry & this.injured){
            throw new IllegalStateException(this.name + " a faim !");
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
        this.hungry = false;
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
}

