public class Vehicle {



    private String name;
    private long id;
    private int speed;



    public String details(){

        return "Vehicle name: " + name + "\n"
                + "Vehicle ID: " + id;

    }

    public Vehicle() {
    }


    public Vehicle(String name, long id, int speed) {
        this.name = name;
        this.id = id;
        this.speed = speed;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public int getSpeed() {
        return speed;
    }

    public void setSpeed(int speed) {
        this.speed = speed;
    }
}
