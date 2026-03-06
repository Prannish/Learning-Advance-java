import java.rmi.Naming;

public class PrimeClient {

    public static void main(String[] args) {

        try {

            PrimeInterface obj =
                    (PrimeInterface) Naming.lookup("rmi://localhost/prime");

            System.out.println(obj.checkPrime(11));

        } catch (Exception e) {
            System.out.println(e);
        }

    }

}