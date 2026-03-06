//WAP showing GridLayout.
import javax.swing.*;
import java.awt.*;

public class GridLayoutExample {
    public static void main(String[] args) {

        JFrame f = new JFrame("GridLayout Example");
        f.setSize(300,300);

        // 3 rows and 2 columns grid
        f.setLayout(new GridLayout(3, 2, 10, 10));
        // last two values = horizontal gap, vertical gap

        // Adding buttons to show the grid arrangement
        f.add(new JButton("Button 1"));
        f.add(new JButton("Button 2"));
        f.add(new JButton("Button 3"));
        f.add(new JButton("Button 4"));
        f.add(new JButton("Button 5"));
        f.add(new JButton("Button 6"));

        f.setVisible(true);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
