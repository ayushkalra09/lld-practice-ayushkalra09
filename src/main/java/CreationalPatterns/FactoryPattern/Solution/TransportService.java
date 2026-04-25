package CreationalPatterns.FactoryPattern.Solution;

public class TransportService {
    public static void main(String[] args) {
        //Direct create objects
        Transport vehicle = TransportFactory.createTransport("bike");   //Runtime
        vehicle.deliver();
    }
}
