/*
* Abstract Products:
    - Engine and Tyre are Abstract Products.
* Concrete Implementations:
    - PetrolEngine, DieselEngine, TubelessTyre, and RadialTyre are concrete implementations of Engine and Tyre, respectively.
* Abstract Factory:
    - CarFactory is the Abstract Factory interface.
* Concrete Factories:
    - LuxuryCarFactory and EconomyCarFactory are Concrete Factories that produce related Products.
*/

// Abstract Product A
interface Engine {
    void createEngine();
}

// Concrete Product A1
class PetrolEngine implements Engine {
    @Override
    public void createEngine() {
        System.out.println("Petrol Engine created");
    }
}

// Concrete Product A2
class DieselEngine implements Engine {
    @Override
    public void createEngine() {
        System.out.println("Diesel Engine created");
    }
}

// Abstract Product B
interface Tyre {
    void createTyre();
}

// Concrete Product B1
class TubelessTyre implements Tyre {
    @Override
    public void createTyre() {
        System.out.println("Tubeless Tyre created");
    }
}

// Concrete Product B2
class RadialTyre implements Tyre {
    @Override
    public void createTyre() {
        System.out.println("Radial Tyre created");
    }
}

// Abstract Factory
interface CarFactory {
    Engine createEngine();

    Tyre createTyre();
}

// Concrete Factory 1
class LuxuryCarFactory implements CarFactory {
    @Override
    public Engine createEngine() {
        return new PetrolEngine();
    }

    @Override
    public Tyre createTyre() {
        return new RadialTyre();
    }
}

// Concrete Factory 2
class EconomyCarFactory implements CarFactory {
    @Override
    public Engine createEngine() {
        return new DieselEngine();
    }

    @Override
    public Tyre createTyre() {
        return new TubelessTyre();
    }
}

public class AbstractFactory {
    public static void main(String[] args) {
        // Creating a luxury car
        CarFactory luxuryCarFactory = new LuxuryCarFactory();
        Engine luxuryCarEngine = luxuryCarFactory.createEngine();
        Tyre luxuryCarTyre = luxuryCarFactory.createTyre();

        System.out.println("Creating Luxury Car:");
        luxuryCarEngine.createEngine();
        luxuryCarTyre.createTyre();

        System.out.println();

        // Creating an economy car
        CarFactory economyCarFactory = new EconomyCarFactory();
        Engine economyCarEngine = economyCarFactory.createEngine();
        Tyre economyCarTyre = economyCarFactory.createTyre();

        System.out.println("Creating Economy Car:");
        economyCarEngine.createEngine();
        economyCarTyre.createTyre();
    }
}
