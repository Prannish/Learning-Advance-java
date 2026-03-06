//Write a GUI program to find sum and difference using MouseAdapter.
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class MouseCalculator {
    public static void main(String[] args) {
        JFrame frame = new JFrame();
        frame.setSize(500, 500);
        frame.setLayout(new FlowLayout());
        JLabel l1=new JLabel("Num1:");
        JTextField t1=new JTextField(10);
        frame.add(l1);frame.add(t1);
        JLabel l2=new JLabel("Num2:");
        JTextField t2=new JTextField(10);
        frame.add(l2);frame.add(t2);
        JButton b1=new JButton("Click Me");
        frame.add(b1);
        JLabel l3=new JLabel();
        b1.addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                int num1=Integer.parseInt(t1.getText());
                int num2=Integer.parseInt(t2.getText());
                l3.setText("Sum="+(num1+num2));
            }
            public void mouseReleased(MouseEvent e) {
                int num1=Integer.parseInt(t1.getText());
                int num2=Integer.parseInt(t2.getText());
                l3.setText("Difference="+(num1-num2));
            }
        });
        frame.add(l3);
        frame.setVisible(true);
    }
}