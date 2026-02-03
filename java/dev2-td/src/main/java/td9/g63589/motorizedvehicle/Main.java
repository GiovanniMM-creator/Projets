package td9.g63589.motorizedvehicle;

public class Main {
    public static void main(String[] args) {
        Moto moto = new Moto("linux" , 150);
        Car car = new Car("Toyota", 200, 5);
        HybridCar hybridcar = new HybridCar("Ubuntu", 100, 5);

        moto.ride(100);

        car.ride(100);
        hybridcar.ride(100);
    }
}
