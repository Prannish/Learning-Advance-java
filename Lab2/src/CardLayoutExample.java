// WAP showing cardLayout.
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class CardLayoutExample {
    public static void main(String[] args) {
        JFrame  f1=new JFrame("CardLayout Example");
        f1.setSize(300,300);
        f1.setLayout(new FlowLayout());
        CardLayout crd=new CardLayout();
        JPanel p1=new JPanel();
        p1.add(new JButton("Hello"));
        JPanel p2=new JPanel();
        p2.add(new JButton("Hi"));
        JPanel p3=new JPanel();
        p3.add(new JButton("Bye"));
        JPanel p4=new JPanel();
        p4.add(new JButton("See Ya"));
        JPanel p5=new JPanel(crd);
        p5.add(p1);
        p5.add(p2);
        p5.add(p3);
        p5.add(p4);
        f1.add(p5);
        JButton b1 =new JButton("Prev");
        JButton b2 =new JButton("Next");
        b1.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                crd.previous(p5);
            }
        });
        b2.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                crd.next(p5);
            }
        });
        f1.add(b1);
        f1.add(b2);
        f1.setVisible(true);
    }
}
