package RMI;

import java.rmi.*;
import java.rmi.registry.*;

public class FacServer {
    public static void main(String[] args) {
        try {
            FactorialImpl obj = new FactorialImpl();
            LocateRegistry.createRegistry(1099);

            Naming.rebind("FactorialService", obj);
            System.out.println("Factorial Server is ready...");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
