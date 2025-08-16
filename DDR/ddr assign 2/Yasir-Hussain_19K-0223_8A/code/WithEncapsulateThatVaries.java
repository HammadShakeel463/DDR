// Program With "Encapsulate That Varies Principle"

/*
* Car interface encapsulates common car behaviors.
* ToyotaCamry class implements the Car interface.
* Changes in car details or new models can be made to the interface and implementing classes.
* Modifications don't affect the rest of the code.
* It follows "Encapsulate What Varies" Principle.
*/

interface Car {
    String getMake();

    String getModel();

    int getYear();

    void displayCarDetails();
}

class ToyotaCamry implements Car {
    private String make = "Toyota";
    private String model = "Camry";
    private int year = 2020;

    @Override
    public String getMake() {
        return make;
    }

    @Override
    public String getModel() {
        return model;
    }

    @Override
    public int getYear() {
        return year;
    }

    @Override
    public void displayCarDetails() {
        System.out.println("Make: " + make);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
    }
}

public class WithEncapsulateThatVaries {
    public static void main(String[] args) {
        Car myCar = new ToyotaCamry();
        myCar.displayCarDetails();
    }
}
