package main;
import shapes.*;

public class Main {
    public static void main(String[] args) {    
    Circle c = new Circle();
    double area = c.area(5.0);
    System.out.println("Area of Circle: " + area);
}
}