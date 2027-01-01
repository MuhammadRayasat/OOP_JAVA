import java.awt.*;
import javax.swing.*;

public class PersonalForm2 {
    public static void main(String[] args) {

        JFrame jf = new JFrame("My Personal Form");

        // Labels
        JLabel j1 = new JLabel("Name:");
        JLabel j2 = new JLabel("Gender:");
        JLabel j3 = new JLabel("Hobbies:");
        JLabel j4 = new JLabel("Address:");

        // TextField
        JTextField jt = new JTextField(20);

        // RadioButtons
        JRadioButton r1 = new JRadioButton("Male");
        JRadioButton r2 = new JRadioButton("Female");

        ButtonGroup bg = new ButtonGroup();
        bg.add(r1);
        bg.add(r2);
        r1.setSelected(true);

        // CheckBoxes
        JCheckBox c1 = new JCheckBox("Cricket");
        JCheckBox c2 = new JCheckBox("Movies");
        JCheckBox c3 = new JCheckBox("Traveling");
        JCheckBox c4 = new JCheckBox("Wait for MNFA");
        JCheckBox c5 = new JCheckBox("Marriage");

        // TextArea
        JTextArea ta = new JTextArea(5, 20);
        JScrollPane sp = new JScrollPane(ta);

        // Button
        JButton jb = new JButton("Submit");

        // Main Layout
        jf.setLayout(new BorderLayout(10, 10));

        // NORTH PANEL
        JLabel title = new JLabel("Personal Registration Form");
        title.setFont(new Font("Arial", Font.BOLD, 20));

        JPanel top = new JPanel();
        top.add(title);

        // CENTER PANEL
        JPanel form = new JPanel();
        form.setLayout(new GridLayout(4, 1, 5, 10));

        // Name Panel
        JPanel p1 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        p1.add(j1);
        p1.add(jt);

        // Gender Panel
        JPanel p2 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        p2.add(j2);
        p2.add(r1);
        p2.add(r2);

        // Hobbies Panel
        JPanel p3 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        p3.add(j3);
        p3.add(c1);
        p3.add(c2);
        p3.add(c3);
        p3.add(c4);
        p3.add(c5);

        // Address Panel
        JPanel p4 = new JPanel(new FlowLayout(FlowLayout.LEFT));
        p4.add(j4);
        p4.add(sp);

        form.add(p1);
        form.add(p2);
        form.add(p3);
        form.add(p4);

        // SOUTH PANEL
        JPanel bottom = new JPanel();
        bottom.add(jb);

        // Adding Panels to BorderLayout
        jf.add(top, BorderLayout.NORTH);
        jf.add(form, BorderLayout.CENTER);
        jf.add(bottom, BorderLayout.SOUTH);

        // ActionListener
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

            if (hobbies.isEmpty())
                hobbies = "No hobby selected";

            JOptionPane.showMessageDialog(
                jf,
                "Name: " + jt.getText()
                + "\nGender: " + choice
                + "\nHobbies: " + hobbies
                + "\nAddress: " + ta.getText()
            );
        });

        jf.setSize(550, 450);
        jf.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        jf.setLocationRelativeTo(null);
        jf.setVisible(true);
    }
}