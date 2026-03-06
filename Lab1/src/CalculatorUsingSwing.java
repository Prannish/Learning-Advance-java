//Write a GUI program to create a simple calculator using swing components.
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class calculator{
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

        JLabel l3 = new JLabel();

        JButton b1 = new JButton("Sum");
        f1.add(b1);

        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                int n1 = Integer.parseInt(t1.getText());
                int n2 = Integer.parseInt(t2.getText());

                l3.setText("sum=" + (n1 + n2 ));

            }
        });

        JButton b2 = new JButton("Difference");
        f1.add(b2);

        b2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                int n1 = Integer.parseInt(t1.getText());
                int n2 = Integer.parseInt(t2.getText());
                l3.setText("Difference=" + (n1 - n2));

            }
        });

        JButton b3 = new JButton("Multiply");
        f1.add(b3);

        b3.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                int n1 = Integer.parseInt(t1.getText());
                int n2 = Integer.parseInt(t2.getText());

                l3.setText("Multiply=" + (n1 * n2 ));

            }
        });

        JButton b4 = new JButton("Division");
        f1.add(b4);

        b4.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                int n1 = Integer.parseInt(t1.getText());
                int n2 = Integer.parseInt(t2.getText());
                l3.setText("Division=" + (n1 / n2 ));

            }
        });

        JButton b5 = new JButton("Remainder");
        f1.add(b5);

        b5.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                int n1 = Integer.parseInt(t1.getText());
                int n2 = Integer.parseInt(t2.getText());
                l3.setText("Remainder=" + (n1 % n2));

            }
        });
        f1.add(l3);
        f1.setVisible(true);
    }
}
