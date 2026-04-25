package LLDProject.RideSharingApp.V2;

public abstract class Vehicle {
    protected String numberPlate;

    public Vehicle(String numberPlate) {
        this.numberPlate = numberPlate;
    }
    //Fare Calc
    public abstract double getFarePerKm();
}
