package creational;

// Product interface
interface Vehicle {
    void drive();
}

// Concrete products
class Car implements Vehicle {
    public void drive() { System.out.println("Car is driving"); }
}

class Bike implements Vehicle {
    public void drive() { System.out.println("Bike is driving"); }
}

// Factory
class VehicleFactory {
    public static Vehicle createVehicle(String type) {
        if (type.equalsIgnoreCase("Car")) return new Car();
        if (type.equalsIgnoreCase("Bike")) return new Bike();
        return null;
    }
}

// Main
public class MainFactory {
    public static void main(String[] args) {
        Vehicle v1 = VehicleFactory.createVehicle("Car");
        Vehicle v2 = VehicleFactory.createVehicle("Bike");
        v1.drive();
        v2.drive();
    }
}

