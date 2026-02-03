package td9.g63589.motorizedvehicle;

import java.util.Objects;

public class Vehicule {
    String brand;
    double maxTank;
    double tank;

    public Vehicule(String brand, double maxTank) {
        this.brand = brand;
        this.maxTank = maxTank;
        this.tank = maxTank;
    }

    public void fillUpGaz(){
        this.tank = this.maxTank;
    }

    public void ride(int distance){
        double litre = distance * 0.1;
        if (this.tank <= 0) {
            this.tank = 0;
            System.out.println("Je suis en panne sèche.");
        } else {
            this.tank -= litre;
            System.out.println("Je roule sur " + distance + " km");
        }
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Vehicule vehicle = (Vehicule) o;
        return Double.compare(maxTank, vehicle.maxTank) == 0 && Double.compare(tank, vehicle.tank) == 0 && Objects.equals(brand, vehicle.brand);
    }

    @Override
    public int hashCode() {
        return Objects.hash(brand, maxTank, tank);
    }
}
