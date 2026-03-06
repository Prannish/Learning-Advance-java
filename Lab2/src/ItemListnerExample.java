//Write a GUI program to show different hobbies and add ItemListener in it.
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class ItemListnerExample extends JFrame implements ItemListener {
    JLabel l1,l2,l3;
    JCheckBox c1,c2;
    public ItemListnerExample(){
        setSize(300,300);
        setLayout(new FlowLayout());
        l1=new JLabel("Hobbies");
        c1=new JCheckBox("Singing");
        c2=new JCheckBox("Dancing");
        c1.addItemListener(this);
        c2.addItemListener(this);
        l2=new JLabel();
        l3=new JLabel();
        add(l1);
        add(c1);
        add(c2);
        add(l2);
        add(l3);
        setVisible(true);
    }

    public void itemStateChanged(ItemEvent e){
        if(e.getSource()==c1)
        {
            if(c1.isSelected())
            {
                l2.setText("Singing Selected");
            }
            else{
                l2.setText("Singing unselected");
            }
        }
        if(e.getSource()==c2)
        {
            if(c2.isSelected()){
                l3.setText("Dancing Selected");
            }
            else{
                l3.setText("Dancing unselected");
            }
        }
    }

    public static void main(String[] args) {
        new ItemListnerExample();
    }

}
