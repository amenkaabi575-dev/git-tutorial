public class Animal {


    private String animal;


    public void run(){

        System.out.printf("The %s is running\n", animal);


    }

    public void jump(){

        System.out.printf("the %s is jumping\n",animal);

    }


    public Animal(String animal) {
        this.animal = animal;
    }

    public Animal() {
    }
}
