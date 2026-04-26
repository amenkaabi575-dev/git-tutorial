public class Vehicle {



    private String name;
    private long id;



    public String details(){

        return "Vehicle name: " + name + "\n"
                + "Vehicle ID: " + id;

    }

    public Vehicle() {
    }

    public Vehicle(String name, long id) {
        this.name = name;
        this.id = id;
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
}
