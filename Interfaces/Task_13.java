class Phone {
    void on() {
        System.out.println("Phone is turning on");
    }
}

interface Camera {
    void takePhoto();
}
interface Player {
    void playMusic();
}

class Smartphone extends Phone implements Camera, Player {
    public void takePhoto() {
        System.out.println("Taking a photo with the smartphone camera");
    }
    public void playMusic() {
        System.out.println("Playing music on the smartphone");
    }
}

public class Task_13 {
    public static void main(String[] args) {
        Smartphone smartphone = new Smartphone();
        smartphone.on();
        smartphone.takePhoto();
        smartphone.playMusic();
    }
}