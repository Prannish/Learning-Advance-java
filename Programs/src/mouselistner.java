import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class mouselistner {
    public static void main(String[]args){
        JFrame f1= new JFrame();
        f1.setSize(200,200);
        f1.setLayout(new FlowLayout());
        JButton b1 = new JButton();
        JLabel l1 = new JLabel("click me");

        b1.addMouseListener(new MouseListener() {
            @Override
            public void mouseClicked(MouseEvent e) {
                l1.setText("Clicked");
            }

            @Override
            public void mousePressed(MouseEvent e) {
                l1.setText("Pressed");
            }

            @Override
            public void mouseReleased(MouseEvent e) {
                l1.setText("Released");
            }

            @Override
            public void mouseEntered(MouseEvent e) {
                l1.setText("Entered");
            }

            @Override
            public void mouseExited(MouseEvent e) {
                l1.setText("Exited");
            }
        });
        f1.add(b1);
        f1.add(l1);
        f1.setVisible(true);
    }
}
