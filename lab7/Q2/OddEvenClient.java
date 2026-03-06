import java.rmi.Naming;

public class OddEvenClient {

    public static void main(String[] args) {

        try {

            OddEvenInterface obj =
                    (OddEvenInterface) Naming.lookup("rmi://localhost/oddeven");

            System.out.println(obj.check(7));

        } catch (Exception e) {
            System.out.println(e);
        }

    }

}
