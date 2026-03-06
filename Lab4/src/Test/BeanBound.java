package Test;

import JavaBean.BoundProperty;

public class BeanBound {

    public static void main(String[] args) {

        BoundProperty b1 = new BoundProperty();

        b1.addPropertyChangeListener(evt -> {
            System.out.println(
                    "Property Changed: Old Value = " +
                            evt.getOldValue() +
                            ", New Value = " +
                            evt.getNewValue()
            );
        });

        b1.setNum(10);
        b1.setNum(20);
        b1.setNum(30);
    }
}
