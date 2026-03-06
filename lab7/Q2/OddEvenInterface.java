import java.rmi.Remote;
import java.rmi.RemoteException;

public interface OddEvenInterface extends Remote {

    String check(int n) throws RemoteException;

}