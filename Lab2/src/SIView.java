import javax.swing.*;
import java.awt.*;

public class SIView extends JFrame {
    JLabel l1, l2, l3;
    JTextField t1, t2, t3;
    JButton b1;
    JLabel resultLabel;

    public SIView() {
        setSize(300, 300);
        setLayout(new FlowLayout());

        l1 = new JLabel("Principal:");
        t1 = new JTextField(10);
        add(l1); add(t1);

        l2 = new JLabel("Rate (%):");
        t2 = new JTextField(10);
        add(l2); add(t2);

        l3 = new JLabel("Time (years):");
        t3 = new JTextField(10);
        add(l3); add(t3);

        b1 = new JButton("Calculate SI");
        add(b1);

        resultLabel = new JLabel();
        add(resultLabel);

        setVisible(true);
    }

    public void showResult(double si) {
        resultLabel.setText("Simple Interest = " + si);
    }
}
