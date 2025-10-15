package RMI;

import java.rmi.*;
import java.rmi.registry.*;

public class PServer {
    public static void main(String[] args) {
        try {
            ProductImpl obj = new ProductImpl();
            LocateRegistry.createRegistry(1099);
            Naming.rebind("ProductService", obj);
            System.out.println("Server is ready...");
        } catch (Exception e) {
            System.out.println("Server exception: " + e);
        }
    }
}
