import java.rmi.Naming;

public class ArmstrongClient {

    public static void main(String[] args) {

        try {

            ArmstrongInterface obj =
                    (ArmstrongInterface) Naming.lookup("rmi://localhost/armstrong");

            System.out.println(obj.checkArmstrong(153));

        } catch (Exception e) {
            System.out.println(e);
        }

    }

}