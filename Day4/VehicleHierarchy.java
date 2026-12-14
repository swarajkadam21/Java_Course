package Day4;
class Vehicle {
    String brand;
    int speed;

    Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    void display() {
        System.out.println("Brand: " + brand);
        System.out.println("Speed: " + speed);
    }
}

class Car extends Vehicle {

    Car(String brand, int speed) {
        super(brand, speed);
    }

    void carDetails() {
        display();
        System.out.println("This is a Car");
    }
}

class Bike extends Vehicle {

    Bike(String brand, int speed) {
        super(brand, speed);
    }

    void bikeDetails() {
        display();
        System.out.println("This is a Bike");
    }
}

public class VehicleHierarchy {
    public static void main(String[] args) {

        Car c = new Car("BMW", 180);
        Bike b = new Bike("Honda", 100);

        c.carDetails();

        b.bikeDetails();
    }
}

