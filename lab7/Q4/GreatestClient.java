import java.rmi.Naming;

public class GreatestClient {

    public static void main(String[] args) {

        try {

            GreatestInterface obj =
                    (GreatestInterface) Naming.lookup("rmi://localhost/greatest");

            int result = obj.greatest(10, 25, 7);

            System.out.println("Greatest number = " + result);

        } catch (Exception e) {
            System.out.println(e);
        }

    }

}