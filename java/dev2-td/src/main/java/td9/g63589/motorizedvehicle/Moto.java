package td9.g63589.motorizedvehicle;

public class Moto extends Vehicule {
    public Moto(String brand, double maxTank) {
        super(brand, maxTank);
    }

    @Override
    public String toString() {
        return "Moto:" +
                "brand : " + brand + '\'' +
                ", maxTank : " + maxTank +
                ", tank : " + tank
                ;
    }
}
