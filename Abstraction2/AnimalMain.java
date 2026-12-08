package Abstraction2;

class Animal{
    void sound() {
        System.out.println(" ");
    }
}

class Dog extends Animal{
    @Override
    public void sound() {
        System.out.println("Woof");
    }
}

class Cat extends Animal{
    @Override
    public void sound() {
        System.out.println("Meow");
    }
}

public class AnimalMain {
    public static void main(String[] args) {
        Animal dog = new Dog();
        Animal cat = new Cat();

        dog.sound();
        cat.sound();
    }
}
