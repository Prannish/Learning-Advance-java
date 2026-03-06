import java.rmi.Remote;
import java.rmi.RemoteException;

public interface ArmstrongInterface extends Remote {

    String checkArmstrong(int n) throws RemoteException;

}