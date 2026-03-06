//Write a GUI program to count the total character and words present in TextArea using KeyListener.
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class KeyListnerExample {
    public static void main(String[] args) {

        JFrame f1 = new JFrame("Character & Word Counter");
        f1.setSize(400,400);
        f1.setLayout(new FlowLayout());

        JTextArea a1 = new JTextArea(7,25);
        f1.add(a1);

        JLabel l1 = new JLabel("Characters: 0   Words: 0");
        f1.add(l1);

        a1.addKeyListener(new KeyListener() {
            public void keyTyped(KeyEvent e) {}

            public void keyPressed(KeyEvent e) {}

            public void keyReleased(KeyEvent e) {
                String text = a1.getText();

                // Count characters
                int charCount = text.length();

                // Count words
                String trimmed = text.trim();
                int wordCount = 0;
                if(!trimmed.isEmpty()) {
                    wordCount = trimmed.split("\\s+").length;
                }

                l1.setText("Characters: " + charCount + "   Words: " + wordCount);
            }
        });

        f1.setVisible(true);
        f1.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}