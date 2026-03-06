//WAP to create a menu and submenu in a frame. Also insert menu items in frame.
import javax.swing.*;
public class Menu {
    public static void main(String[] args) {
        JFrame f1 = new JFrame();
        f1.setTitle("Menu Example");
        f1.setSize(300, 300);
        JMenuBar mb = new JMenuBar();
        JMenu m1 = new JMenu("File");
        JMenu m2 = new JMenu("Edit");
        JMenu m3 = new JMenu("Help");
        JMenu m4 = new JMenu("About");
        mb.add(m1);
        mb.add(m2);
        mb.add(m3);
        mb.add(m4);
        JMenu m5 = new JMenu("New");
        JMenuItem m6 = new JMenuItem("Open");
        JMenuItem m7 = new JMenuItem("Save");
        JMenuItem m8 = new JMenuItem("Exit");
        m1.add(m5);
        m1.add(m6);
        m1.add(m7);
        m1.add(m8);
        JMenuItem m9=new JMenuItem("Project");
        JMenuItem m10=new JMenuItem("Module");
        JMenuItem m11=new JMenuItem("Souce File");
        m5.add(m9);m5.add(m10);m5.add(m11);
        f1.setJMenuBar(mb);
        f1.setVisible(true);
    }
}