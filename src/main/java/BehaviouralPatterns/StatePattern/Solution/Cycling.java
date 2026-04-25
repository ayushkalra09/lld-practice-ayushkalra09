package BehaviouralPatterns.StatePattern.Solution;

public class Cycling implements TransportationMode{
    @Override
    public int calcETA() {
        System.out.println("Calculating ETA for cycling");
        return 5;
    }

    @Override
    public String getDirection() {
        return "Directions for cycling";
    }
}
