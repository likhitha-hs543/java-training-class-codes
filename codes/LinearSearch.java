import java.util.*;

public class LinearSearch {

    // Method for Linear Search
    public static int linearSearch(int[] arr, int key) {
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                return i;  // return index if found
            }
        }
        return -1; // return -1 if not found
    }

    public static void main(String args[]) {
        Scanner s = new Scanner(System.in);

        System.out.println("Enter the size of array:");
        int size = s.nextInt();
        int arr[] = new int[size];

        System.out.println("Enter the elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = s.nextInt();
        }

        System.out.println("Enter the element to be searched:");
        int key = s.nextInt();

        // Call method
        int index = linearSearch(arr, key);

        if (index != -1) {
            System.out.println("Element found at index: " + index);
        } else {
            System.out.println("Element not found");
        }
    }
}
