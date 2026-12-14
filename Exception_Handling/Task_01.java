
public class Task_01 {
    public static void main(String[] args) {

        int a = 10;
        int b = 0;

        try {
            int result = a / b;
            System.out.println(result);
        }
        catch (ArithmeticException e) {  //Use Exception class to catch all exceptions
            System.out.println("Cannot divide by zero!");
        }

        System.out.println("Program finished");
    }
}

