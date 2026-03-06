package Test;

import JavaBean.UserBean;
import javax.swing.*;
import java.awt.event.*;

public class SwingBeanDemo extends JFrame {

    private JTextField txtUser;
    private JPasswordField txtPass;
    private JButton btnSubmit;

    public SwingBeanDemo() {

        setTitle("JavaBean with Swing");
        setSize(350, 200);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel lblUser = new JLabel("Username:");
        lblUser.setBounds(30, 30, 80, 25);
        add(lblUser);

        txtUser = new JTextField();
        txtUser.setBounds(120, 30, 150, 25);
        add(txtUser);

        JLabel lblPass = new JLabel("Password:");
        lblPass.setBounds(30, 70, 80, 25);
        add(lblPass);

        txtPass = new JPasswordField();
        txtPass.setBounds(120, 70, 150, 25);
        add(txtPass);

        btnSubmit = new JButton("Submit");
        btnSubmit.setBounds(120, 110, 100, 30);
        add(btnSubmit);

        // Button action
        btnSubmit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                UserBean user = new UserBean();
                user.setUsername(txtUser.getText());
                user.setPassword(new String(txtPass.getPassword()));

                JOptionPane.showMessageDialog(
                        null,
                        "Username: " + user.getUsername() +
                                "\nPassword: " + user.getPassword()
                );
            }
        });
    }

    public static void main(String[] args) {
        new SwingBeanDemo().setVisible(true);
    }
}
