package td9.g63589.motorizedvehicle;

public class Car extends Vehicule{
    int nSeats;
    public Car(String brand, double maxTank,int nSeats) {
        super(brand, maxTank);
        this.nSeats = nSeats;
    }

    @Override
    public String toString() {
        return "Car{" +
                "brand='" + brand + '\'' +
                ", nSeats=" + nSeats +
                ", maxTank=" + maxTank +
                ", tank=" + tank +
                '}';
    }

}
