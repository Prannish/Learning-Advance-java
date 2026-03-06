//WAP to create a user registration form without using layout manager.
import javax.swing.*;
import java.awt.*;
public class LoginFormWithoutLayoutManager {
    public static void main(String[] args) {
        JFrame f1 = new JFrame("Login Form");
        f1.setSize(300, 300);
        f1.setLocation(400,250);
        f1.setLayout(null);
        JLabel l1=new JLabel("User System Login Form");
        l1.setBounds(100,10,200,20);
        JLabel l2=new JLabel("Enter Username:");
        l2.setBounds(30,40,200,20);
        JTextField t1=new JTextField();
        t1.setBounds(150,40,200,20);
        JLabel l3=new JLabel("Enter Password");
        l3.setBounds(30,70,200,20);
        JPasswordField t2=new JPasswordField();
        t2.setBounds(150,70,200,20);
        JButton b1=new JButton("Login");
        b1.setBounds(100,100,100,20);
        JButton b2=new JButton("Cancel");
        b2.setBounds(220,100,100,20);
        f1.add(l1);f1.add(l2);f1.add(t1);f1.add(l3);
        f1.add(t2);f1.add(b1);f1.add(b2);
        f1.setVisible(true);
    }
}