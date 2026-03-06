package JavaBean;

import java.beans.*;
import java.io.Serializable;

public class ConstraintProperty implements Serializable {

    private String name;
    private PropertyChangeSupport pcs;
    private VetoableChangeSupport vcs;

    public ConstraintProperty() {
        pcs = new PropertyChangeSupport(this);
        vcs = new VetoableChangeSupport(this);
    }

    public String getName() {
        return name;
    }

    public void setName(String newName) throws PropertyVetoException {

        String oldName = this.name;

        // Ask listeners if change is allowed
        vcs.fireVetoableChange("name", oldName, newName);

        // If not vetoed, update value
        this.name = newName;

        // Notify listeners
        pcs.firePropertyChange("name", oldName, newName);
    }

    public void addPropertyChangeListener(PropertyChangeListener l) {
        pcs.addPropertyChangeListener(l);
    }

    public void removePropertyChangeListener(PropertyChangeListener l) {
        pcs.removePropertyChangeListener(l);
    }

    public void addVetoableChangeListener(VetoableChangeListener l) {
        vcs.addVetoableChangeListener(l);
    }

    public void removeVetoableChangeListener(VetoableChangeListener l) {
        vcs.removeVetoableChangeListener(l);
    }
}
