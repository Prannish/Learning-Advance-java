import java.rmi.Naming;
import java.rmi.RemoteException;
import java.rmi.server.UnicastRemoteObject;

public class GreatestServer extends UnicastRemoteObject implements GreatestInterface {

    protected GreatestServer() throws RemoteException {
        super();
    }

    public int greatest(int a, int b, int c) throws RemoteException {

        int max = a;

        if (b > max)
            max = b;

        if (c > max)
            max = c;

        return max;
    }

    public static void main(String[] args) {

        try {

            GreatestServer obj = new GreatestServer();

            Naming.rebind("greatest", obj);

            System.out.println("Greatest Server Ready");

        } catch (Exception e) {
            System.out.println(e);
        }

    }

}