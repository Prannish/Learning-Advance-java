import javax.swing.*;
import java.awt.*;

public class ImageInsertion {
    public static void main(String []args){
        JFrame f1 = new JFrame("Image");
        f1.setSize(300,300);
        f1.setLayout(null);
        JPanel p1 = new JPanel(){
            public void paint(Graphics g){
                g.setColor(Color.RED);
                g.drawRect(10,10,100,100);
                g.fillRect(20,20,50,50);
                g.setColor(Color.BLUE);
                g.drawLine(20,20,100,110);
                g.setColor(Color.GREEN);
                g.fillOval(50,50,70,80);
        }
    };
    p1.setBounds(10,10,500,500);
    f1.add(p1);
    f1.setVisible(true);
}}
