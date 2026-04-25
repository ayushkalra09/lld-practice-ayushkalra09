package BehaviouralPatterns.StatePattern.Solution;

public class Train implements TransportationMode{
    @Override
    public int calcETA() {
        System.out.println("Calculating ETA for train");
        return 2;
    }

    @Override
    public String getDirection() {
        return "Directions for train";
    }
}
