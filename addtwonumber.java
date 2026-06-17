import javax.swing.*;
import java.awt.event.*;

class Test
 {
    public static void main(String[] args)
     {
        // Create Frame
        JFrame f = new JFrame("Add Two Numbers");

        // Create Labels
        JLabel l1 = new JLabel("First Number:");
        l1.setBounds(30, 50, 100, 30);
        JLabel l2 = new JLabel("Second Number:");
        l2.setBounds(30, 100, 100, 30);
        JLabel l3 = new JLabel("Result:");
        l3.setBounds(30, 150, 100, 30);

        // Create TextFields
        JTextField t1 = new JTextField();
        t1.setBounds(150, 50, 150, 30);
        JTextField t2 = new JTextField();
        t2.setBounds(150, 100, 150, 30);
        JTextField t3 = new JTextField();
        t3.setBounds(150, 150, 150, 30);
        t3.setEditable(false); // result should not be editable

        // Create Button
        JButton b = new JButton("Add");
        b.setBounds(150, 200, 80, 40);

        // Action Listener for Button
        b.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                try {
                    int num1 = Integer.parseInt(t1.getText());
                    int num2 = Integer.parseInt(t2.getText());
                    int sum = num1 + num2;
                    t3.setText(String.valueOf(sum));
                } catch (NumberFormatException ex) {
                    JOptionPane.showMessageDialog(f, "Please enter valid numbers!");
                }
            }
        });

        // Add components to Frame
        f.add(l1);
        f.add(l2);
        f.add(l3);
        f.add(t1);
        f.add(t2);
        f.add(t3);
        f.add(b);

        // Frame settings
        f.setSize(400, 300);
        f.setLayout(null);
        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}