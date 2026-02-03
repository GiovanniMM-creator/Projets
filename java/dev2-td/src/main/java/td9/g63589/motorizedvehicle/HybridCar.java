package td9.g63589.motorizedvehicle;

public class HybridCar extends Car{
    public HybridCar(String brand, double maxTank, int nSeats) {
        super(brand, maxTank, nSeats);
    }

    public void ride(int distance){
        double litre = distance * 0.05;
        if (this.tank <= 0) {
            this.tank = 0;
            System.out.println("Je suis en panne sèche.");
        } else {
            this.tank -= litre;
            System.out.println("Je roule sur " + distance + " km");
        }
    }
}
