package RMI;

import java.rmi.*;

public interface FactorialInterface extends Remote {
    long getFactorial(int number) throws RemoteException;
}
