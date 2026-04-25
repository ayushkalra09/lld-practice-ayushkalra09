package BehaviouralPatterns.StatePattern.Solution;

public class WithStatePattern {
    public static void main(String[] args) {
        DirectionService directionService = new DirectionService(new Car());
        directionService.setTransportationMode(new Cycling());

        System.out.println(directionService.getETA());
        System.out.println(directionService.getDirection());
    }
}
