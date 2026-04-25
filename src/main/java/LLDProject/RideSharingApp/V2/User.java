package LLDProject.RideSharingApp.V2;

public abstract class User {
    protected String name;
    protected String email;
    protected Location location;

    public User(String name, String email, Location location) {
        this.name = name;
        this.email = email;
        this.location = location;
    }

    //Getters and Setters

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    //any other methods?
    public abstract void notify(String msg);
}
