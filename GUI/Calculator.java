
import java.awt.*;
import javax.swing.*;

public class Calculator {

    public static void main(String[] args) {
        new Calculator();
    }

    Calculator() {

        JFrame jf = new JFrame("Rayasat's Calculator");

        jf.setSize(450, 400);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jf.setLayout(new BorderLayout());

        // Display
        JTextField jt = new JTextField();
        jt.setPreferredSize(new Dimension(100, 50));

        // Main Panel
        JPanel mainPanel = new JPanel(new BorderLayout(5, 5));

        mainPanel.add(jt, BorderLayout.NORTH);

        // Button Panel
        JPanel buttonPanel = new JPanel(new GridLayout(4, 4, 5, 5));

        JButton[] buttons = {
            new JButton("1"),
            new JButton("2"),
            new JButton("3"),
            new JButton("+"),

            new JButton("4"),
            new JButton("5"),
            new JButton("6"),
            new JButton("-"),

            new JButton("7"),
            new JButton("8"),
            new JButton("9"),
            new JButton("*"),

            new JButton("0"),
            new JButton("C"),
            new JButton("="),
            new JButton("/")
        };

        for (JButton b : buttons) {
            buttonPanel.add(b);
        }

        mainPanel.add(buttonPanel, BorderLayout.CENTER);

        jf.add(mainPanel, BorderLayout.CENTER);

        jf.setVisible(true);
    }
}
