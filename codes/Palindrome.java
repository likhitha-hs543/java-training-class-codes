import java.util.*;

public class Palindrome {
    public static int Sum(int num) {
        int rev = 0;
        while (num > 0) {
            int rem = num % 10;
            rev = rev*10+rem;
            num /= 10;
        }
        return rev;

    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = sc.nextInt();
        int sum = Sum(num);

        if(sum==num){
            System.out.println("Palindrome");
        }
        else{
            System.out.println("Not a Palindrome");
        }
    }
}