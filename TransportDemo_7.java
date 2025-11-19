// Interface containing string constants for vehicle types
interface VehicleType {
    String CAR = "Car";
    String BIKE = "Bike";
    String TRUCK = "Truck";
}

// Abstract class Vehicle
abstract class Vehicle {
    String type;   // instance variable to store vehicle category

    Vehicle(String type) {
        this.type = type;
    }

    void displayType() {
        System.out.println("Vehicle Type: " + type);
    }
}

// Car class extending Vehicle
class Car extends Vehicle {
    Car(String type) {
        super(type);
    }
}

// Bike class extending Vehicle
class Bike extends Vehicle {
    Bike(String type) {
        super(type);
    }
}

// Truck class extending Vehicle
class Truck extends Vehicle {
    Truck(String type) {
        super(type);
    }
}

// Demo class
public class TransportDemo_7 {
    public static void main(String[] args) {

        Car car = new Car(VehicleType.CAR);
        Bike bike = new Bike(VehicleType.BIKE);
        Truck truck = new Truck(VehicleType.TRUCK);

        car.displayType();
        bike.displayType();
        truck.displayType();
    }
}
