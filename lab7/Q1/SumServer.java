import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class SumServer extends UnicastRemoteObject implements SumInterface {

    public SumServer() throws RemoteException {
        super();
    }

    public int sum(int a, int b, int c) {
        return a + b + c;
    }

    public static void main(String[] args) {

        try {

            SumServer obj = new SumServer();

            Naming.rebind("sum", obj);

            System.out.println("Sum Server is ready...");

        } catch (Exception e) {
            System.out.println(e);
        }

    }
}