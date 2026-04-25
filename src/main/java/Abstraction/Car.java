package Abstraction;

public class Car extends Vehicle{
    Car(String brand, int tyreCount){
        super(brand, tyreCount);
    }

    @Override
    void start(){
        System.out.println("Car has started");
    }

    @Override
    void displayInfo(){
        System.out.println("Car details:");
        System.out.println("Car brand: "+this.brand+"; Tyre Count: "+this.tyreCount);
    }
}
