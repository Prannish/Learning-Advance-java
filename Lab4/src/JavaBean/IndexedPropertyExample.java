package JavaBean;

import java.io.Serializable;

public class IndexedPropertyExample implements Serializable {

    private String[] country = new String[4];

    public IndexedPropertyExample() { }

    // Indexed getter
    public String getCountry(int index) {
        return country[index];
    }

    // Indexed setter
    public void setCountry(int index, String value) {
        country[index] = value;
    }

    // (Optional but recommended) Full array getter
    public String[] getCountry() {
        return country;
    }
}
