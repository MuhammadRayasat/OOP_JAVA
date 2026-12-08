package Abstraction2;

class Vehicle {
    void start() {
        System.out.println("Vehicle starting");
    }
}

class Car extends Vehicle {
    void start() {
        System.out.println("Car starting");
    }
    void playRadio(){
        System.out.println("Radio playing");
    }
}

public class VehicleMain {
    static void main(String[] args) {
        Vehicle car = new Car();
        car.start();
        ((Car) car).playRadio();
    }
}
