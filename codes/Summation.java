import java.util.*;

public class Summation {
    public static int Sum(int num) {
        int sum = 0;
        while (num > 0) {
            int rem = num % 10;
            sum += rem;
            num /= 10;
        }
        return sum;

    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = sc.nextInt();
        int sum = Sum(num);
        if (sum > 9) {
            int res = Sum(sum);
            System.out.println(res);
        }else{
            System.out.println(sum);
        }
    }
}