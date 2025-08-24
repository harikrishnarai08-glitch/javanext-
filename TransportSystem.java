abstract class Vehicle {
    private String model;
    private int speed;

    public Vehicle(String model, int speed) {
        if (speed < 0) throw new IllegalArgumentException("Invalid speed");
        this.model = model;
        this.speed = speed;
    }

    public String getModel() { return model; }
    public int getSpeed() { return speed; }
}

class Car extends Vehicle {
    public Car(String model, int speed) {
        super(model, speed);
    }
}

class Bike extends Vehicle {
    public Bike(String model, int speed) {
        super(model, speed);
    }
}

public class TransportSystem {
    public static void main(String[] args) {
        try {
            Car car = new Car("Tesla", 120);
            Bike bike = new Bike("Yamaha", 80);
            System.out.println(car.getModel() + " speed: " + car.getSpeed());
            System.out.println(bike.getModel() + " speed: " + bike.getSpeed());
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}