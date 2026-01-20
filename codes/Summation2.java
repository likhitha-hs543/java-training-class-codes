import java.util.*;

public class Summation2 {
    public static int Sum(int num) {
        int t = num;
        int sum = 0;
        while (num > 0) {
            int rem = num % 10;
            sum += rem;
            num /= 10;
        }
        int res = t / sum;
        return res;

    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number:");
        int num = sc.nextInt();
        int sum = Sum(num);
        System.out.println(sum);
    }
}