// Program Without "Encapsulate That Varies Principle"

/*
 * The Car Class contains Details about the Car.
 * If additional details need to be added to Car Class,
 * then becomes prone to modifications.
*/

class Car {
    private String make;
    private String model;
    private int year;

    public Car(String make, String model, int year) {
        this.make = make;
        this.model = model;
        this.year = year;
    }

    public void displayCarDetails() {
        System.out.println("Make: " + make);
        System.out.println("Model: " + model);
        System.out.println("Year: " + year);
    }
}

public class WithoutEncapsulateThatVaries {
    public static void main(String[] args) {
        System.out.println("Hi Worlds");
        Car myCar = new Car("Toyota", "Camry", 2020);
        myCar.displayCarDetails();
    }
}
