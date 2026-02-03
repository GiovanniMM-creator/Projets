package td2;

/**
 * Represents a dog inside the program
 * @author Giovanni
 */
public class Dog {
    String name;
    int wight; //poids en Kilos du chien
    boolean hungry = false;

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
        if(this.hungry){
            System.out.println(this.name + " a faim !");
        }else {
            System.out.println(this.name + "  court comme un fou !");
            this.hungry = false;
        }
    }
    void eat(){
        this.hungry = false;
    }
}

