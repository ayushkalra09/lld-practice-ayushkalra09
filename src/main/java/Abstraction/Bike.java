package Abstraction;

public class Bike extends Vehicle{
    Bike(String brand, int tyreCount){
        super(brand, tyreCount);
    }

    @Override
    void start(){
        System.out.println("Bike has started");
    }

    @Override
    void displayInfo(){
        System.out.println("Bike details:");
        System.out.println("Bike brand: "+this.brand+"; Tyre Count: "+this.tyreCount);
    }
}
