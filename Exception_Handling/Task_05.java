
import java.io.FileReader;
import java.io.IOException;

public class Task_05 {

    // Method for reading file
    static void readFile() throws IOException {

        FileReader file = new FileReader("data.txt");

        int character;

        while ((character = file.read()) != -1) {
            System.out.print((char) character);
        }

        file.close();
    }

    public static void main(String[] args) {

        try {
            readFile();
        }
        catch (IOException e) {
            System.out.println("Unable to read file!");
        }

        System.out.println("Program finished");
    }
}
