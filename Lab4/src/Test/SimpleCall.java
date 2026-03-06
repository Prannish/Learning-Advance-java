package Test;

import JavaBean.SimpleProperty;

public class SimpleCall {

    public static void main(String[] args) {

        SimpleProperty s1 = new SimpleProperty();
        s1.setName("Pranish");
        s1.setAddress("Jyabahal");

        System.out.println(s1.toString());
    }
}
