// import java.util.Scanner;
import java.awt.*;
import javax.swing.*;
public class Form {
    public static void main(String[] args) {
        JFrame jf = new JFrame("My Submssion Form");
        JLabel jl1 = new JLabel("Name: ");
        JLabel jl2 = new JLabel("Gender: ");
        JTextField jt = new JTextField(15);
        JRadioButton r1 = new JRadioButton("Male");
        JRadioButton r2 = new JRadioButton("Female");
        JButton jb = new JButton("Submit");
        ButtonGroup bg = new ButtonGroup();
        bg.add(r1);
        bg.add(r2);

        jf.setSize(450,300);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jf.setLayout(new FlowLayout());
        jf.add(jl1);
        jf.add(jt);
        jf.add(jl2);
        jf.add(r1);
        jf.add(r2);
        jf.add(jb);

        r1.setSelected(true);
       

        jb.addActionListener(e -> {
            String choice="Male";
            if(r2.isSelected())
            choice = "Female";
        
            JOptionPane.showMessageDialog(jf,"Name: "+jt.getText()+"\nGender: "+ choice);
        });
        jf.setVisible(true);
    }
}