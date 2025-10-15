package RMI;

import java.rmi.server.*;
import java.rmi.*;

public class FactorialImpl extends UnicastRemoteObject implements FactorialInterface {

    protected FactorialImpl() throws RemoteException {
        super();
    }

    public long getFactorial(int number) throws RemoteException {
        long fact = 1;
        for (int i = 1; i <= number; i++) {
            fact *= i;
        }
        return fact;
    }
}
