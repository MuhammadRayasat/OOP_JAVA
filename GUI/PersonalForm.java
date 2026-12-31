// import java.util.Scanner;
import java.awt.*;
import javax.swing.*;
public class PersonalForm {
    public static void main(String[] args) {
        JFrame jf = new JFrame("My Personal Form");
        JLabel j1 = new JLabel("Name");
        JLabel j2 = new JLabel("Gender");
        JLabel j3 = new JLabel("Hobbies");
        JLabel j4 = new JLabel("Address");
        JTextField jt = new JTextField(25);
        JRadioButton r1 = new JRadioButton("Male");
        JRadioButton r2 = new JRadioButton("Female");
        JCheckBox c1 = new JCheckBox("Cricket");
        JCheckBox c2 = new JCheckBox("Movies");
        JCheckBox c3 = new JCheckBox("Traveling");
        JCheckBox c4 = new JCheckBox("wait for MNFA");
        JCheckBox c5 = new JCheckBox("Marriage");
        JTextArea ta = new JTextArea(10, 25);
        ButtonGroup bg = new ButtonGroup();
        JButton jb = new JButton("Submit");
        bg.add(r1);
        bg.add(r2);

        jf.setSize(300, 400);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jf.setLayout(new FlowLayout());
        jf.add(j1);
        jt.setText("Enter Your Name Here!");
        jf.add(jt);

        jf.add(j2);
        jf.add(r1);
        jf.add(r2);
        r1.setSelected(true);
        jf.add(r1);
        jf.add(r2);

        jf.add(j3);
        jf.add(c1);
        jf.add(c2);
        jf.add(c3);
        jf.add(c4);
        jf.add(c5);
        jf.add(j4);
        JScrollPane sp = new JScrollPane(ta);
        jf.add(sp);
        jf.add(jb);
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
                hobbies += "wait for MNFA, ";
            if (c5.isSelected())
                hobbies += "Marriage, ";

            JOptionPane.showMessageDialog(jf, "Name: " + jt.getText() + "\nGender: " + choice + "\nHobbies: "
                    + hobbies + "\nAddress: " + ta.getText());
        });

        jf.setVisible(true);
    }
}