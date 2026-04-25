package Abstraction;

public class Main {
    public static void main(String[] args) {
        Car c1 = new Car("Toyota", 4);
        Bike b1 = new Bike("Yamaha", 2);

        c1.start();
        b1.start();

        c1.displayInfo();
        b1.displayInfo();
    }
}
