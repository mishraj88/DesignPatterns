package dev.mishraj.design.pattern.factory;

interface Vehicle {
    String getType();
}

class Car implements Vehicle {
    @Override
    public String getType() {
        return "Car";
    }
}

class Bike implements Vehicle {
    @Override
    public String getType() {
        return "Bike";
    }
}

class Truck implements Vehicle {
    @Override
    public String getType() {
        return "Truck";
    }
}

abstract class VehicleFactory {
    abstract Vehicle createVehicle();
}

class CarFactory extends VehicleFactory {
    // Write your code here
    public Vehicle createVehicle(){
        return new Car();
    }
}

class BikeFactory extends VehicleFactory {
    // Write your code here
    public Vehicle createVehicle() {
        return new Bike();
    }
}

class TruckFactory extends VehicleFactory {
    // Write your code here
    public Vehicle createVehicle() {
        return new Truck();
    }
}

public class FactoryDemo {

    static VehicleFactory factory;
    public static void main(String[] args) {

        factory = new CarFactory();

        Vehicle vehicle = factory.createVehicle();

        assert vehicle.getClass() == Car.class;

        System.out.println("vehicle type: "+vehicle.getType());

    }
}
