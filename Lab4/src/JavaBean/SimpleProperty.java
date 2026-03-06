package JavaBean;
import java.io.Serializable;

public class SimpleProperty implements Serializable {

    private String name;
    private String address;

    public SimpleProperty() { }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    @Override
    public String toString() {
        return "Name = " + name + ", Address = " + address;
    }
}
