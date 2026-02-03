package td12;

public enum Transport {
    AIRPLANE(900),
    BOAT(40),
    CAR(120),
    TRAIN(300),
    TRUCK(100);

    private final int speed; // km/h

    // Constructeur
    Transport(int speed) {
        this.speed = speed;
    }

    // Getter
    public int getSpeed() {
        return speed;
    }
}
