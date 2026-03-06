import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
class squarecalculator{
    public static void main(String[] args) {
        JFrame f1 = new JFrame("Calculator");
        f1.setSize(300,300);
        f1.setLayout(new FlowLayout());
        JLabel l1 = new JLabel("NUmber 1");
        JTextField t1 = new JTextField(10);
        f1.add(l1);
        f1.add(t1);

        JLabel l4 = new JLabel();

        JButton b1 = new JButton("Cube");
        f1.add(b1);

        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                int n1 = Integer.parseInt(t1.getText());
                l4.setText("cube =" + (n1 * n1 * n1));

            }
        });

        JButton b2 = new JButton("Square");
        f1.add(b2);

        b2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {

                int n1 = Integer.parseInt(t1.getText());
                l4.setText("Square =" + (n1 * n1));

            }
        });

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