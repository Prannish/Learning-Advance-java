import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
public class ItemListnerExample extends JFrame implements ItemListener {
        JLabel l1,l2,l3;
        JCheckBox c1,c2;
        public ItemListnerExample(){
            setSize(300,300);
            setLayout(new FlowLayout());
            l1=new JLabel("Course");
            c1=new JCheckBox("Java");
            c2=new JCheckBox("Python");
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
                    l2.setText("Java Selected");
                }
                else{
                    l2.setText("Java unselected");
                }
            }
            if(e.getSource()==c2)
            {
                if(c2.isSelected()){
                    l3.setText("Python Selected");
                }
                else{
                    l3.setText("Python unselected");
                }
            }
        }

    public static void main(String[] args) {
        new ItemListnerExample();
    }

}
