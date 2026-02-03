package td9.g63589.pets;

public class Main {
    public static void main(String[] args) {
        Animals rex = new Animals("Rex", 10);
        Dog medor = new Dog("Medor", 60);
        Cat felix = new Cat("Felix", 5);
        rex.run();
        medor.run();
        felix.run();

    }
}
