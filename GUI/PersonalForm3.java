// import java.util.Scanner;

import javax.swing.*;
import java.awt.*;
import java.util.concurrent.Flow;
public class PersonalForm3 {
    public static void main(String[] args) {
        JFrame jf = new JFrame("User Registration Form");
        jf.setSize(400,450);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jf.setLayout(new GridLayout(6,1));

        JLabel j1 = new JLabel("User Registration Form");
        JPanel jp1 = new JPanel(new FlowLayout(FlowLayout.CENTER));
        jp1.add(j1);

        JLabel j2 = new JLabel("First Name: ");
        JTextField t1 = new JTextField(10);
        JLabel j3 = new JLabel("Last Name: ");
        JTextField t2 = new JTextField(10);
        JPanel jp2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        jp2.add(j2);
        jp2.add(t1);
        jp2.add(j3);
        jp2.add(t2);

        JLabel j4 = new JLabel("Gender: ");
        JRadioButton r1 = new JRadioButton("Male");
        JRadioButton r2 = new JRadioButton("Female");
        ButtonGroup bg = new ButtonGroup();
        r1.setSelected(true);
        bg.add(r1);
        bg.add(r2);

        JPanel jp3 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        jp3.add(j4);
        jp3.add(r1);
        jp3.add(r2);

        JLabel j5 = new JLabel("Hobbies");
        JCheckBox c1 = new JCheckBox("Cricket");
        JCheckBox c2 = new JCheckBox("Movies");
        JCheckBox c3 = new JCheckBox("Traveling");
        JCheckBox c4 = new JCheckBox("Wait for MNFA");
        JCheckBox c5 = new JCheckBox("Marriage");
        
        JPanel jp4 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        jp4.add(c1);
        jp4.add(c2);
        jp4.add(c3);
        jp4.add(c4);
        jp4.add(c5);

        JLabel j6 = new JLabel("Address: ");
        JTextArea ta = new JTextArea(5, 20);
        JPanel jp5 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        jp5.add(j6);
        jp5.add(ta);

        JButton jb = new JButton("Submit");
        jb.addActionListener(e -> {
            String choice = "Male";
            if (r2.isSelected())
                choice = "Female";

            String hobbies = "";
            if (c1.isSelected())
                hobbies += "Cricket, ";
            if (c2.isSelected())
                hobbies += "Movies, ";
            if (c3.isSelected())
                hobbies += "Traveling, ";
            if (c4.isSelected())
                hobbies += "Wait for MNFA, ";
            if (c5.isSelected())
                hobbies += "Marriage, ";

            JOptionPane.showMessageDialog(jf,"First Name: "+t1.getText()+"\nLast Name: "+t2.getText()+"\nGender: "+ choice + "\nHobbies: "+hobbies+"\nAddress: "+ta.getText());
        });

        jf.add(jp1);
        jf.add(jp2);
        jf.add(jp3);
        jf.add(jp4);
        jf.add(jp5);
        jf.add(jb);

        jf.setVisible(true);


    }
}