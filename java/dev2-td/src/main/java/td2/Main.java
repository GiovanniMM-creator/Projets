package td2;

public class Main {
    public static void main(String[] args) {
        Dog medor = new Dog("Medor",60);
        medor.bark();
        Dog milou = new Dog("Milou",7);
        milou.bark();
        medor.run();
        milou.run();
        milou.hungry = true;
        milou.run();

    }
}
