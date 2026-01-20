//the number's production and addition gives same ans
public class SpecialOrNot {
    private static int add(int num){
        int sum = 0;
        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }
        return sum;
    }

    private static int prod(int num){
        int product = 1;
        while (num > 0) {
            product *= num % 10;
            num /= 10;
        }
        return product;
    }
    public static void main(String[] args) {
        int num = 123;
        if (add(num) == prod(num)) {
            System.out.println("Special Number");
        } else {
            System.out.println("Not a Special Number");
        }
    }
}
