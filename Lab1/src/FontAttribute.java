//WAP to change font attributes and color of different components in swing.
import javax.swing.*;
import java.awt.*;

public class FontAttribute {
    public static void main(String[] args) {
        JFrame f1 = new JFrame("Font Attribute Example");
        f1.setSize(300, 200);
        f1.setLayout(new FlowLayout());
        f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        // Label with font and color
        JLabel l1 = new JLabel("Font Attribute:");
        l1.setFont(new Font("Times New Roman", Font.BOLD, 20));
        l1.setForeground(Color.BLUE);

        // TextField with background and text color
        JTextField t1 = new JTextField(10);
        t1.setBackground(Color.BLACK);
        t1.setForeground(Color.WHITE);

        // Add components to frame
        f1.add(l1);
        f1.add(t1);

        // Make frame visible
        f1.setVisible(true);
    }
}
