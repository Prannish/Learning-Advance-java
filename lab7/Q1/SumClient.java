import java.rmi.Naming;

public class SumClient {

    public static void main(String[] args) {

        try {

            SumInterface s = (SumInterface) Naming.lookup("rmi://localhost/sum");

            int result = s.sum(5, 3, 2);

            System.out.println("Sum = " + result);

        } catch (Exception e) {
            System.out.println(e);
        }

    }

}