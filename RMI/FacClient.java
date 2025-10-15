package RMI;

import java.rmi.*;
import java.util.Scanner;

public class FacClient {
    public static void main(String[] args) {
        try {
            FactorialInterface fi = (FactorialInterface) Naming.lookup("rmi://localhost/FactorialService");

            Scanner sc = new Scanner(System.in);
            System.out.print("Enter an integer to compute factorial: ");
            int number = sc.nextInt();
            long result = fi.getFactorial(number);

            System.out.println("Factorial of " + number + " is: " + result);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
