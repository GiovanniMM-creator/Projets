package td9.g63589.pets;

import java.util.Random;

public class Cat extends Animals{
    public Cat(String name, int weight) {
        super(name, weight);
    }

    void meow(){
        /**
         * Tell the td1.Dog to bark
         */
        if (this.weight > 30){
            System.out.println(this.name + " a dit Meuw !");
        } else if (this.weight < 10) {
            System.out.println(this.name + " a dit Rrrrr Rrrr!");
        } else {
            System.out.println(this.name + " a dit Meeeoooww !");
        }
    }

    void meow(int nbRepeat){
        if (nbRepeat < 0){
            throw new IllegalArgumentException("Attention nombre negative !");
        }
        for(int i = 0; i<nbRepeat; i++){
            meow();
        }
    }

    @Override
    void run(){
        if(this.hungry) {
            throw new IllegalStateException(this.name + " a faim !");
        }else if(this.injured){
            throw new IllegalStateException(this.name + " est blesse !");
        }else {
            System.out.println(this.name + " court comme un fou !");
            this.hungry = true;
        }
    }

    @Override
    String sound(){
        if (this.weight < 10) {
            return "Rrrrr rrrr";
        } else if (this.weight < 30) {
            return "Meow";
        } else {
            return "MEEEEOOOW";
        }
    }
}
