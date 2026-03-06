import java.rmi.Remote;
import java.rmi.RemoteException;

public interface SumInterface extends Remote {

    // Remote method
    int sum(int a, int b, int c) throws RemoteException;

}