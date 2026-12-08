
interface Bicycle {
    void applyBrake(int dec);
    void speedUp(int inc);
}

class HeroCycle implements Bicycle{
    int speed = 10;
    public void applyBrake(int dec){
        speed = speed - dec;
    }
    public void speedUp(int inc){
        speed = speed + inc;
    }

    public void displaySpeed(){
        System.out.println("Current speed: " + speed);
    }
}

public class Task_07 {
    public static void main(String[] args) {
        HeroCycle hero = new HeroCycle();
        hero.speedUp(5);
        hero.displaySpeed();
        hero.applyBrake(2);
        hero.displaySpeed();
    }
}