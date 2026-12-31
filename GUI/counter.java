import java.awt.*;
import javax.swing.*;

public class counter {
    int counter =0;
    public static void main(String[] args) {
        new counter();
    }

    public counter (){
        JFrame jf = new JFrame(); // Constructor accept Title
        jf.setTitle("My Counter");
        jf.setSize(500,400);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JTextField tf = new JTextField(); // Text Field accept No of Col.
        tf.setColumns(15);


        JButton btn1 = new JButton(); // constructor can accept Text 
        btn1.setText("Increment");
        btn1.addActionListener(e -> {
            System.out.println("Button Clicked");
            counter++;
            tf.setText("Increasing: "+ counter);
        });
        
        
        JButton btn2 = new JButton("Decrement");
        btn2.addActionListener(e -> {
            System.out.println("Button Clicked");
            counter--;
            tf.setText("Decreasing: "+ counter);
        });

        JPanel pnl = new JPanel(); // Panel to hold the components
        pnl.add(tf);
        pnl.add(btn1);
        pnl.add(btn2);
        jf.add(pnl);

        jf.setVisible(true);
    }
}
