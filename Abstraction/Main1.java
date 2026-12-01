abstract class Animal {
    abstract void sound();
}
class Dog extends Animal {
    @Override
    void sound() {
        System.out.println("Woof");
    }
}
class Cat extends Animal {
    @Override 
    void sound(){
        System.out.println("Meow");
    }
}
class Cow extends Animal {
    @Override 
    void sound(){
        System.out.println("Moo");
    }
}

public class Main1 {
    public static void main(String[] args) {
        Dog dog = new Dog();
        Cat cat = new Cat();
        Cow cow = new Cow();

        dog.sound();
        cat.sound();
        cow.sound();        
    }
}