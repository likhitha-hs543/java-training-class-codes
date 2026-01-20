import java.util.Scanner;

public class PosChanged {
    
    // Method to sort the array in ascending order and return swap count
    public static int sortArray(int[] a) {
        int temp;
        int count = 0;
        int size = a.length;

        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (a[i] < a[j]) {
                    temp = a[i];
                    a[i] = a[j];
                    a[j] = temp;
                    count++;
                }
            }
        }
        return count; // return number of swaps
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input size
        System.out.print("Enter the size: ");
        int size = sc.nextInt();

        int[] a = new int[size];

        // Input elements
        System.out.println("Enter elements:");
        for (int i = 0; i < size; i++) {
            a[i] = sc.nextInt();
        }

        // Call method
        int swaps = sortArray(a);

        // Print result
        System.out.println("Ascending order:");
        for (int num : a) {
            System.out.println(num);
        }
        System.out.println("Position (swap count): " + swaps);
    }
}
