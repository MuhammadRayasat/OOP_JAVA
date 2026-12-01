abstract class Employee{
    String name;

    Employee(String name){
        this.name = name;
    }

    abstract double salary();
}

class Manager extends Employee{

    double salary;
    Manager(String name, double salary){
        super(name);
        this.salary = salary;
    }


    @Override
    double salary() {
        return salary;
    }
}

public class Main2 {
    public static void main(String[] args) {
        Employee manager = new Manager("John", 5000.0);
        System.out.println(manager.name + "'s salary: " + manager.salary());

    }
}