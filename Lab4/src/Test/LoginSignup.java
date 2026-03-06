package Test;

import JavaBean.UserBean;
import DAO.UserDAO;
import javax.swing.*;

public class LoginSignup extends JFrame {

    private JTextField txtUser;
    private JPasswordField txtPass;
    private JButton btnLogin, btnSignup;

    public LoginSignup() {

        setTitle("Login / Signup");
        setSize(350, 220);
        setLayout(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JLabel lblUser = new JLabel("Username:");
        lblUser.setBounds(40, 40, 80, 25);
        add(lblUser);

        txtUser = new JTextField();
        txtUser.setBounds(130, 40, 150, 25);
        add(txtUser);

        JLabel lblPass = new JLabel("Password:");
        lblPass.setBounds(40, 80, 80, 25);
        add(lblPass);

        txtPass = new JPasswordField();
        txtPass.setBounds(130, 80, 150, 25);
        add(txtPass);

        btnLogin = new JButton("Login");
        btnLogin.setBounds(60, 130, 90, 30);
        add(btnLogin);

        btnSignup = new JButton("Signup");
        btnSignup.setBounds(180, 130, 90, 30);
        add(btnSignup);

        btnLogin.addActionListener(e -> login());
        btnSignup.addActionListener(e -> signup());
    }

    private void login() {

        UserBean user = new UserBean();
        user.setUsername(txtUser.getText());
        user.setPassword(new String(txtPass.getPassword()));

        UserDAO dao = new UserDAO();

        if (dao.login(user)) {
            JOptionPane.showMessageDialog(this, "Login Successful");
        } else {
            JOptionPane.showMessageDialog(this, "Invalid Username or Password");
        }
    }

    private void signup() {

        UserBean user = new UserBean();
        user.setUsername(txtUser.getText());
        user.setPassword(new String(txtPass.getPassword()));

        UserDAO dao = new UserDAO();

        if (dao.signup(user)) {
            JOptionPane.showMessageDialog(this, "Signup Successful");
        } else {
            JOptionPane.showMessageDialog(this, "Signup Failed");
        }
    }

    public static void main(String[] args) {
        new LoginSignup().setVisible(true);
    }
}
