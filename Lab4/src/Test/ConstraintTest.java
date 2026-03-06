package TestBean;

import JavaBean.ConstraintProperty;
import java.beans.PropertyVetoException;

public class ConstraintTest {

    public static void main(String[] args) {

        ConstraintProperty c1 = new ConstraintProperty();

        // Veto rule
        c1.addVetoableChangeListener(evt -> {
            String newName = (String) evt.getNewValue();

            if (newName == null || newName.trim().isEmpty()) {
                throw new PropertyVetoException(
                        "Name cannot be empty",
                        evt
                );
            }
        });

        // Property change listener
        c1.addPropertyChangeListener(evt -> {
            System.out.println(
                    "Property Changed: " +
                            evt.getOldValue() +
                            " -> " +
                            evt.getNewValue()
            );
        });

        try {
            c1.setName("Ram");
            c1.setName("Raju");
            c1.setName("Raja");
        } catch (PropertyVetoException e) {
            System.out.println("Change Rejected: " + e.getMessage());
        }
    }
}
