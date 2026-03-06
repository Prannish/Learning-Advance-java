//WAP to create drop down list and table in swing.
import javax.swing.*;
import java.awt.*;

public class DropdownListAndTable {
    public static void main(String[] args) {
        // Create frame
        JFrame f = new JFrame("Dropdown and Table");
        f.setSize(400, 300);
        f.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        f.setLayout(new FlowLayout());

        // Create a label
        JLabel label = new JLabel("Select Course:");
        f.add(label);

        // Create dropdown (JComboBox)
        String courses[] = {"Java", "Python", "C++", "C#", "HTML"};
        JComboBox<String> comboBox = new JComboBox<>(courses);
        f.add(comboBox);

        // Table data
        String columnNames[] = {"ID", "Name", "Course"};
        String data[][] = {
                {"1", "Pranish", "Java"},
                {"2", "Sita", "Python"},
                {"3", "Ram", "C++"},
                {"4", "Gita", "C#"}
        };

        // Create table
        JTable table = new JTable(data, columnNames);

        // Add table inside scroll pane
        JScrollPane sp = new JScrollPane(table);
        sp.setPreferredSize(new Dimension(350, 120));
        f.add(sp);

        // Make frame visible
        f.setVisible(true);
    }
}

