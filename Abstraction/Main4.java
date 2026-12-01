abstract class Person {
    abstract void work();

}
class Teacher extends Person {
    @Override
    void work() {
        System.out.println("Teaching students");
    }
}
class Student extends Person {
    @Override
    void work() {
        System.out.println("Studying");
    }
}

public class Main4 {
    public static void main(String[] args) {
        Person teacher = new Teacher();
        Person student = new Student();

        teacher.work();
        student.work();
    }
}