//Write a GUI program to find square root and cube root of a number.
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class Root{
    public static void main(String[] args) {
        JFrame f1 = new JFrame("Calculator");
        f1.setSize(300,300);
        f1.setLayout(new FlowLayout());
        JLabel l1 = new JLabel("Enter a number:");
        JTextField t1 = new JTextField(10);
        f1.add(l1);
        f1.add(t1);

        JLabel l4 = new JLabel();

        JButton b3 = new JButton("Cube root");
        f1.add(b3);

        b3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                int n1 = Integer.parseInt(t1.getText());
                l4.setText("Cube root=" + Math.cbrt(n1));

            }
        });

        JButton b4 = new JButton("Square root");
        f1.add(b4);

        b4.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                int n1 = Integer.parseInt(t1.getText());
                l4.setText("Square root =" + Math.sqrt(n1));

            }
        });


        f1.add(l4);
        f1.setVisible(true);
    }
}