package Abstraction;

public abstract class Vehicle {
    String brand;
    int tyreCount;

    Vehicle(String brand, int tyreCount){
        this.brand = brand;
        this.tyreCount = tyreCount;
    }

    abstract void start();
    abstract void displayInfo();
}
