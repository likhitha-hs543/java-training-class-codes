import java.util.*;

public class RevNum {
    private static void Rev(int num) {
        int rev = 0;
        while (num > 0) {
            rev = rev * 10 + num % 10;
            num = num / 10;
        }
        System.out.println("Reversed Number: " + rev);
    }
}

public static void main(String[] args) {
    Scanner s = new Scanner(System.in);
    System.out.println("Enter a number");
    int num = s.nextInt();
    // Rev r = new Rev();
    // r.Rev(num);
    RevNum.Rev(num);
}
