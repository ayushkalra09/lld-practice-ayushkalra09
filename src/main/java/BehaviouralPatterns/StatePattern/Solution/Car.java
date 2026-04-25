package BehaviouralPatterns.StatePattern.Solution;

public class Car implements TransportationMode{
    @Override
    public int calcETA() {
        System.out.println("Calculating ETA for car");
        return 3;
    }

    @Override
    public String getDirection() {
        return "Directions for car";
    }
}
