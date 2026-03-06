//Write a program showing WindowListener
import javax.swing.*;
import java.awt.event.*;
public class WindowListenerExample {
    public static void main(String[] args) {
        JFrame f1 = new JFrame("Window Listener Example");
        f1.setSize(300, 300);
        f1.addWindowListener(new WindowListener() {
            public void windowOpened(WindowEvent e) {System.out.println("Window opened");}
            public void windowClosing(WindowEvent e) {System.out.println("Window closing");}
            public void windowClosed(WindowEvent e) {System.out.println("Window closed");}
            public void windowIconified(WindowEvent e) {System.out.println("Window iconified");}
            public void windowDeiconified(WindowEvent e) {System.out.println("Window deiconified");}
            public void windowActivated(WindowEvent e) {System.out.println("Window activated");}
            public void windowDeactivated(WindowEvent e) {System.out.println("Window deactivated");}
        });
        f1.setVisible(true);
        f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}
