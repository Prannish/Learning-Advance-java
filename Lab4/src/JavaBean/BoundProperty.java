package JavaBean;

import java.beans.PropertyChangeListener;
import java.beans.PropertyChangeSupport;
import java.io.Serializable;

public class BoundProperty implements Serializable {

    private int num;
    private PropertyChangeSupport pcs;

    public BoundProperty() {
        pcs = new PropertyChangeSupport(this);
    }

    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        int oldNum = this.num;
        this.num = num;
        pcs.firePropertyChange("num", oldNum, num);
    }

    public void addPropertyChangeListener(PropertyChangeListener listener) {
        pcs.addPropertyChangeListener(listener);
    }

    public void removePropertyChangeListener(PropertyChangeListener listener) {
        pcs.removePropertyChangeListener(listener);
    }
}
