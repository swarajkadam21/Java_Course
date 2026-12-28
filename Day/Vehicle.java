 class Vehicle {
     String brand; int speed;
    Vehicle(String brand,int speed) {
        this.brand=brand; this.speed=speed;
    }
    void displayDetails() {
        System.out.println(brand+" Speed: "+speed);
    }
}
class Car extends Vehicle {
    int seats;
    Car(String b,int s,int seats) {
        super(b,s); this.seats=seats;
    }
    @Override void displayDetails() {
        super.displayDetails();
        System.out.println("Seats: "+seats);
    }
}
class Bike extends Vehicle {
    int engineCC;
    Bike(String b,int s,int cc) {
        super(b,s); engineCC=cc;
    }
    @Override void displayDetails() {
        super.displayDetails();
        System.out.println("Engine CC: "+engineCC);
    }
}
 class Main {
    public static void main(String[] args) {
        Vehicle v1=new Car("Toyota",150,15);
        Vehicle v2=new Bike("Honda",100,120);
        v1.displayDetails(); v2.displayDetails();
    }
}
