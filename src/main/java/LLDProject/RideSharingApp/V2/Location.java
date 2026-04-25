package LLDProject.RideSharingApp.V2;

public class Location {
    double latitude;
    double longitude;

    public Location(double latitude, double longitude) {
        this.latitude = latitude;
        this.longitude = longitude;
    }

    public double getLatitude() {
        return latitude;
    }

    public double getLongitude() {
        return longitude;
    }

    public double calcDistance(Location two){
        //Euclidean Distance
        // Haversine Formula (Two points on sphere)

        double dx = this.getLatitude() - two.getLatitude();
        double dy = this.getLongitude() - two.getLongitude();

        return Math.sqrt(dx*dx + dy*dy);
    }
}
