
public class Task_02 {
    public static void main(String[] args) {

        int[] numbers = {10, 20, 30};

        try {
            System.out.println(numbers[5]);
        }
        catch (ArithmeticException e) {
            System.out.println("Math error!");
        }
        catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Invalid array index!");
        }
        catch (Exception e) {
            System.out.println("Something went wrong!");
        }

        System.out.println("Program finished");
    }
}
