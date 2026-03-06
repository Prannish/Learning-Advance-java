//Write a swing program to create frame and add labels, textfields and button to create a login form .
import javax.swing.*;
import java.awt.*;
public class LoginForm {
    public static void main(String[] args) {
        JFrame f1 = new JFrame("Login Form");
        f1.getContentPane().setBackground(Color.BLACK);
        f1.setSize(300, 300);
        f1.setLocation(400,250);
        f1.setLayout(new FlowLayout());
        JLabel l1=new JLabel("User System Login Form");
        l1.setForeground(Color.RED);
        l1.setFont(new Font("Elephant", Font.PLAIN, 20));
        JLabel l2=new JLabel("Enter Username");
        JTextField t1=new JTextField(10);
        t1.setForeground(Color.WHITE);
        t1.setBackground(Color.RED);
        JLabel l3=new JLabel("Enter Password");
        JPasswordField t2=new JPasswordField(10);
        JButton b1=new JButton("Login");
        f1.add(l1);f1.add(l2);f1.add(t1);f1.add(l3);f1.add(t2);f1.add(b1);
        f1.setVisible(true);
    }
}