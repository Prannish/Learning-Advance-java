import javax.swing.*;
import java.awt.*;

public class BoxLayoutExample {
    public static void main(String[] args) {
        Frame f1= new Frame();
        f1.setSize(300,300);
        f1.setLayout(new BoxLayout(f1,BoxLayout.X_AXIS));
        f1.add(new Button("b1"));
        f1.add(new Button("b2"));
        f1.add(new Button("b3"));
        f1.add(new Button("b4"));
        f1.add(new Button("b5"));
        f1.setVisible(true);

    }
}
