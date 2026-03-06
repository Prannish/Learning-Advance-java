import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class PrimeServer extends UnicastRemoteObject implements PrimeInterface {

    protected PrimeServer() throws RemoteException {
        super();
    }

    public String checkPrime(int n) throws RemoteException {

        if (n <= 1)
            return "Not Prime";

        for (int i = 2; i <= n / 2; i++) {
            if (n % i == 0)
                return "Composite";
        }

        return "Prime";
    }

    public static void main(String[] args) {

        try {

            PrimeServer obj = new PrimeServer();

            Naming.rebind("prime", obj);

            System.out.println("Prime Server Ready");

        } catch (Exception e) {
            System.out.println(e);
        }

    }

}