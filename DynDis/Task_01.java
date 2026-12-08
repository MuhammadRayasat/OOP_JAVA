
public class Vehicle {
    void start(){
        System.out.println("Vehicle is starting");
    }
}

class Car extends Vehicle {
    void start(){
        System.out.println("Car is starting");
    }
    void PlayRadio(){
        System.out.println("Radio is Playing");
    }
}


public class Task_01 {
    public static void main(String[] args) {
        Car c = new Car();
        c.start();
        c.PlayRadio();
    }
}