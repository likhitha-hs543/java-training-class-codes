import java.util.*;

public class Exceptions {
    public static class NotEligibleException extends Exception {
        public String getMessage() {
            return "Not eligible to vote.... Go and study......";
        }
    }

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
