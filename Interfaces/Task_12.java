interface Camera {
    void takePhoto();
}
interface Player {
    void playMusic();
}

class Smartphone implements Camera, Player {
    public void takePhoto() {
        System.out.println("Taking a photo with the smartphone camera");
    }
    public void playMusic() {
        System.out.println("Playing music on the smartphone");
    }
}

public class Task_12 {
    public static void main(String[] args) {
        Smartphone smartphone = new Smartphone();
        smartphone.takePhoto();
        smartphone.playMusic();
    }
}