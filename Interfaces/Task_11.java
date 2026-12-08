interface Switchable {
    void turnOn();
    void turnOff();
}
class Fan implements Switchable {
    public void turnOn() {
        System.out.println("Fan is turned on");
    }
    public void turnOff() {
        System.out.println("Fan is turned off");
    }
}

class Bulb implements Switchable {
    public void turnOn() {
        System.out.println("Bulb is turned on");
    }
    public void turnOff() {
        System.out.println("Bulb is turned off");
    }
}

public class Task_11 {
    public static void main(String[] args) {
        Switchable fan = new Fan();
        fan.turnOn();
        fan.turnOff();

        Switchable bulb = new Bulb();
        bulb.turnOn();
        bulb.turnOff();
    }
}