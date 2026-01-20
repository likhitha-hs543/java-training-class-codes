package Exceptions;
import java.util.*;
public class Vote {
    public static void main(String[] args) throws NotEligibleException {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter age: ");
        int age = sc.nextInt();

        if (age >= 18) {
            System.out.println("Eligible to vote");
            
        } else 
        throw new NotEligibleException();
            
    }
}
