package BehaviouralPatterns.StatePattern.Problem;

enum TransportationMode{
    WALKING, CYCLING, CAR, TRAIN
}

public class DirectionService {
    private TransportationMode mode;

    public DirectionService(TransportationMode mode) {
        this.mode = mode;
    }

    public void setMode(TransportationMode mode){
        this.mode = mode;
    }

    //Method to calc ETA based upon transportation Mode
    public int getETA(){
        switch(mode){
            case WALKING:
                System.out.println("Calc ETA for walking 10");
                return 10;
            case CYCLING:
                System.out.println("Calc ETA for cycling 5");
                return 5;
            case TRAIN:
                System.out.println("Calc ETA for train 2");
                return 2;
            case CAR:
                System.out.println("Calc ETA for car 3");
                return 3;
            default:
                throw new IllegalArgumentException("Unknown mode");
        }
    }

    public String getDirection(){
        switch(mode){
            case WALKING:
                return "Directions for walking";
            case CYCLING:
                return "Directions for cycling";
            case TRAIN:
                return "Directions for train";
            case CAR:
                return "Directions for car";
            default:
                return "No directions available for selected mode";
        }
    }
}
