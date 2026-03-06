import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class ArmstrongServer extends UnicastRemoteObject implements ArmstrongInterface {

    protected ArmstrongServer() throws RemoteException {
        super();
    }

    public String checkArmstrong(int n) throws RemoteException {

        int original = n;
        int sum = 0;
        int r;

        while (n > 0) {

            r = n % 10;
            sum = sum + (r * r * r);
            n = n / 10;

        }

        if (sum == original)
            return "Armstrong Number";
        else
            return "Not Armstrong Number";

    }

    public static void main(String[] args) {

        try {

            ArmstrongServer obj = new ArmstrongServer();

            Naming.rebind("armstrong", obj);

            System.out.println("Armstrong Server Ready");

        } catch (Exception e) {
            System.out.println(e);
        }

    }

}