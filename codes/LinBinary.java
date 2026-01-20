import java.util.Arrays;
import java.util.Scanner;

public class LinBinary {
    public static int LinarySearch(int a[], int key) {
        int count = 0;
        for (int i = 0; i < a.length; i++) {
            count++;
            if (a[i] == key) {
                System.out.println("Linear Search Count: " + count);
                return key;
            }
        }
        return -1;
    }

    public static int BinarySearch(int a[], int key) {
        Arrays.sort(a);
        int s = 0;
        int d = a.length - 1;
        int count = 0;
        while (s <= d) {
            count++;
            int m = (s + d) / 2;
            if (a[m] == key) {
                System.out.println("Binary Search Count: " + count);
                return key;
            } else if (a[m] > key)
                d = m - 1;
            else
                s = m + 1;
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.println("Enter the size: ");
        int size = s.nextInt();
        int a[] = new int[size];
        System.out.println("Enter the elements: ");
        for (int i = 0; i < a.length; i++) {
            a[i] = s.nextInt();
        }
        System.out.println("Enter the element to search");
        int key = s.nextInt();
        int result = BinarySearch(a, key);
        if (result == key)
            System.out.println(key);
        else
            System.out.println(-1);
    }
}