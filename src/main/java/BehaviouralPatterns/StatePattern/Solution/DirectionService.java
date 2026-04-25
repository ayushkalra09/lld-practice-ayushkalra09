package BehaviouralPatterns.StatePattern.Solution;

public class DirectionService {
    TransportationMode transportationMode;

    DirectionService(TransportationMode transportationMode){
        this.transportationMode = transportationMode;
    }

    public void setTransportationMode(TransportationMode transportationMode){
        this.transportationMode = transportationMode;
    }

    //delegating the work to the current state's concrete class
    public int getETA(){
        return transportationMode.calcETA();
    }

    public String getDirection(){
        return transportationMode.getDirection();
    }
}
