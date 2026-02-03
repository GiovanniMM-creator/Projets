package td8;

public class Ex4 {
    public static void main (String[] args){
        Dog médor = new Dog ("Médor", 5);
        System.out.println("Médor pèse " + médor.getWeight());
        modify(médor);
        System.out.println("Médor pèse à présent " + médor.getWeight());
    }
    public static void modify (Dog myDog){
        myDog.setWeight(10);
    }
}
