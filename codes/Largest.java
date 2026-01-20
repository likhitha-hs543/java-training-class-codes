import java.util.*;

class Largest {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int size = s.nextInt();
        int a[] = new int[size];
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < size; i++) {
            a[i] = s.nextInt();
        }
        int largest = a[0];
        for (int i = 1; i < size; i++) {
            if (a[i] > largest) {
                largest = a[i];
            }
        }
        System.out.println("Largest element: " + largest);
    }
}
