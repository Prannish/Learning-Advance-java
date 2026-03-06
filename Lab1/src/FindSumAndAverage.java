//Write a GUI program to ask user for 3 numbers and find sum and average. Input 3 TextField (num1,num2,num3) and 2 Button (for sum and average).
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class FindSumAndAverage{
    public static void main(String[] args) {
        JFrame f1 = new JFrame("Calculator");
        f1.setSize(300,300);
        f1.setLayout(new FlowLayout());
        JLabel l1 = new JLabel("Number 1");
        JTextField t1 = new JTextField(10);
        f1.add(l1);
        f1.add(t1);

        JLabel l2 = new JLabel("Number 2");
        JTextField t2 = new JTextField(10);
        f1.add(l2);
        f1.add(t2);

        JLabel l3 = new JLabel("Number 3");
        JTextField t3 = new JTextField(10);
        f1.add(l3);
        f1.add(t3);

        JLabel l4 = new JLabel();
        JLabel l5 = new JLabel();

        JButton b1 = new JButton("Sum");
        f1.add(b1);

        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                int n1 = Integer.parseInt(t1.getText());
                int n2 = Integer.parseInt(t2.getText());
                int n3 = Integer.parseInt(t3.getText());

                l4.setText("sum=" + (n1 + n2 + n3));
            }
        });

        JButton b2 = new JButton("Average");
        f1.add(b2);
        b2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                int n1 = Integer.parseInt(t1.getText());
                int n2 = Integer.parseInt(t2.getText());
                int n3 = Integer.parseInt(t3.getText());

                l4.setText("Average=" + ((n1 + n2 + n3)/2));
            }
        });
        f1.add(l4);
        f1.add(l5);
        f1.setVisible(true);
    }
}