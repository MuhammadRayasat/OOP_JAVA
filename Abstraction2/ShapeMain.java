package Abstraction2;

class Shape {
    public void draw() {
        System.out.println("Drawing nothing");
    }
}

class Circle extends Shape {
    @Override
    public void draw() {
        System.out.println("Drawing a circle");
    }
}

class Square extends Shape {
    @Override
    public void draw() {
        System.out.println("Drawing a square");
    }
}


public class ShapeMain {
    public static void main(String[] args) {
        Shape[] shapes = { new Circle(), new Square() };

        for (Shape shape : shapes) {
            shape.draw();
        }
    }
}
