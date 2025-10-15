package RMI;

import java.rmi.*;

public class PClient {
    public static void main(String[] args) {
        try {
            Product product = (Product) Naming.lookup("rmi://localhost/ProductService");
            int result = product.multiply(7, 6);
            System.out.println("Product is: " + result);
        } catch (Exception e) {
            System.out.println("Client exception: " + e);
        }
    }
}
