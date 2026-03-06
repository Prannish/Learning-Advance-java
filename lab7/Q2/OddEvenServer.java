import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class OddEvenServer extends UnicastRemoteObject implements OddEvenInterface {

    protected OddEvenServer() throws RemoteException {
        super();
    }

    public String check(int n) throws RemoteException {

        if (n % 2 == 0)
            return "Even";
        else
            return "Odd";

    }

    public static void main(String[] args) {

        try {

            OddEvenServer obj = new OddEvenServer();

            Naming.rebind("oddeven", obj);

            System.out.println("OddEven Server Ready");

        } catch (Exception e) {
            System.out.println(e);
        }

    }

}