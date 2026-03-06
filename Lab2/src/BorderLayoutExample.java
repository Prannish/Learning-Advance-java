//WAP showing BorderLayout.
import javax.swing.*;
import java.awt.*;

public class BorderLayoutExample {
    public static void main(String[] args) {
        JFrame f1=new JFrame("BorderLayout");
        f1.setSize(300,300);
        f1.setLayout(new BorderLayout());
        f1.add(new JButton("East"),BorderLayout.EAST);
        f1.add(new JButton("West"),BorderLayout.WEST);
        f1.add(new JButton("North"),BorderLayout.NORTH);
        f1.add(new JButton("South"),BorderLayout.SOUTH);
        f1.add(new JButton("Center"),BorderLayout.CENTER);
        f1.setVisible(true);
    }
}
