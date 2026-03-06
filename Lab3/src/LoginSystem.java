import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class LoginSystem {

    public static void main(String[] args) {

        JFrame f1 = new JFrame("DashBoard");
        f1.setSize(300, 200);
        f1.setLayout(new FlowLayout());

        JButton b1 = new JButton("SignUp");
        JButton b2 = new JButton("Login");

        b1.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                JFrame f2 = new JFrame("SignUp");
                f2.setSize(250, 300);
                f2.setLayout(new FlowLayout());

                JLabel l0 = new JLabel("Name:");
                JTextField t0 = new JTextField(10);
                f2.add(l0);
                f2.add(t0);

                JLabel l1 = new JLabel("Username:");
                JTextField t1 = new JTextField(10);
                f2.add(l1);
                f2.add(t1);

                JLabel l2 = new JLabel("Email:");
                JTextField t2 = new JTextField(10);
                f2.add(l2);
                f2.add(t2);

                JLabel l3 = new JLabel("Password:");
                JPasswordField t3 = new JPasswordField(10);
                f2.add(l3);
                f2.add(t3);

                JButton b3 = new JButton("SignUp");
                f2.add(b3);

                b3.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {

                        String name = "root";
                        String pass = "1234";
                        String url = "jdbc:mysql://localhost:3306/loginsystem";

                        String sql = "CREATE TABLE IF NOT EXISTS user (id INT PRIMARY KEY AUTO_INCREMENT,"
                                + "username VARCHAR(50), name VARCHAR(30), email VARCHAR(30), password VARCHAR(30))";

                        String sql2 = "INSERT INTO user(username,name,email,password) VALUES(?,?,?,?)";

                        try {
                            Class.forName("com.mysql.cj.jdbc.Driver");
                            Connection con = DriverManager.getConnection(url, name, pass);

                            Statement st = con.createStatement();
                            st.executeUpdate(sql);

                            PreparedStatement ps = con.prepareStatement(sql2);
                            ps.setString(1, t1.getText());
                            ps.setString(2, t0.getText());
                            ps.setString(3, t2.getText());
                            ps.setString(4, t3.getText());
                            ps.executeUpdate();

                            JOptionPane.showMessageDialog(null, "Signup successful!");

                            JFrame f4 = new JFrame();
                            f4.setSize(200, 200);
                            f4.setLayout(new FlowLayout());
                            f4.add(new JLabel("User Registered!"));
                            f4.setVisible(true);

                        } catch (Exception ex) {
                            JOptionPane.showMessageDialog(null, ex.getMessage());
                        }
                    }
                });

                f2.setVisible(true);
            }
        });

        b2.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {

                JFrame f3 = new JFrame("Login");
                f3.setSize(300, 200);
                f3.setLayout(new FlowLayout());

                JLabel ul = new JLabel("Username:");
                JTextField ut = new JTextField(10);
                JLabel pl = new JLabel("Password:");
                JPasswordField pt = new JPasswordField(10);

                JButton loginBtn = new JButton("Login");

                f3.add(ul);
                f3.add(ut);
                f3.add(pl);
                f3.add(pt);
                f3.add(loginBtn);

                loginBtn.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {

                        String username = ut.getText();
                        String password = new String(pt.getPassword());

                        String dbuser = "root";
                        String dbpass = "1234";
                        String url = "jdbc:mysql://localhost:3306/loginsystem";

                        String query = "SELECT * FROM user WHERE username=? AND password=?";

                        try {
                            Class.forName("com.mysql.cj.jdbc.Driver");
                            Connection con = DriverManager.getConnection(url, dbuser, dbpass);

                            PreparedStatement ps = con.prepareStatement(query);
                            ps.setString(1, username);
                            ps.setString(2, password);

                            ResultSet rs = ps.executeQuery();

                            if (rs.next()) {
                                JOptionPane.showMessageDialog(null, "Login Successful!");

                                JFrame success = new JFrame();
                                success.setSize(200, 200);
                                success.setLayout(new FlowLayout());
                                success.add(new JLabel("Welcome, " + username + "!"));
                                success.setVisible(true);

                            } else {
                                JOptionPane.showMessageDialog(null, "Invalid username or password.");
                            }

                        } catch (Exception ex) {
                            JOptionPane.showMessageDialog(null, ex.getMessage());
                        }
                    }
                });

                f3.setVisible(true);
            }
        });
        f1.add(b1);
        f1.add(b2);
        f1.setVisible(true);
    }
}
