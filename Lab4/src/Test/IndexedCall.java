package Test;

import JavaBean.IndexedPropertyExample;

public class IndexedCall {

    public static void main(String[] args) {

        IndexedPropertyExample i1 = new IndexedPropertyExample();

        i1.setCountry(0, "Nepal");
        i1.setCountry(1, "Bhutan");
        i1.setCountry(2, "China");
        i1.setCountry(3, "India");

        for (int i = 0; i < 4; i++) {
            System.out.println(i1.getCountry(i));
        }
    }
}
