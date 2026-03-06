import javax.swing.*;
import java.awt.*;
public class Fontchange {
    public static void main(String[] args) {
        JFrame f1 = new JFrame();
        f1.setSize(300,300);
        f1.setLayout(new FlowLayout());
        JLabel l1 = new JLabel("Hello");
        l1.setFont(new Font("Times New Roman",Font.BOLD,20));
        l1.setForeground(Color.BLUE);
        JTextField t1=new JTextField(10);
        t1.setBackground(Color.BLACK);
        t1.setForeground(Color.WHITE);
        f1.add(l1);
        f1.add(t1);
        ImageIcon i1 = new ImageIcon("src/girl.jpg");
        Image img=i1.getImage();
        Image Scale = img.getScaledInstance(100,100,Image.SCALE_SMOOTH);
        ImageIcon i2 = new ImageIcon(Scale);
        JLabel l2= new JLabel(i2);
        f1.add(l2);
        f1.setVisible(true);
    }}
