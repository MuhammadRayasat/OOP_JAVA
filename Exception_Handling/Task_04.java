
public class Task_04 {
    public static void main(String[] args) {

        int age = 15;

        if (age < 18) {
            throw new ArithmeticException("You are not eligible!"); // Throwing Exception (Use Any Excpetion Class)
        }

        System.out.println("You are eligible!");
    }
}
