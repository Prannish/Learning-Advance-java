//WAP to create different 2D shapes in swing.
import javax.swing.*;
import java.awt.*;
public class Different2D {
    public static void main(String []args){

        JFrame f1 = new JFrame("2D");
        f1.setSize(400,400);
        f1.setLayout(null);

        JPanel p1 = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);

                g.setColor(Color.RED);
                g.drawRect(10,10,100,100);
                g.fillRect(20,20,50,50);

                g.setColor(Color.BLUE);
                g.drawLine(20,20,100,110);

                g.setColor(Color.GREEN);
                g.fillOval(50,50,70,80);
            }
        };

        p1.setBounds(10,10,350,350);
        f1.add(p1);

        f1.setVisible(true);
        f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
