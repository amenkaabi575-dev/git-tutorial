public class Animal {


    private String animal;


    public void run(){

        System.out.printf("The %s is running", animal);


    }


    public Animal(String animal) {
        this.animal = animal;
    }

    public Animal() {
    }
}
