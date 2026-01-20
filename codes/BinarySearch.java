import java.util.*;

public class BinarySearch {

    // Method for Binary Search
    public static int binarySearch(int[] arr, int key) {
        int low = 0, high = arr.length - 1;

        while (low <= high) {
            int mid = (low + high) / 2;  // middle index

            if (arr[mid] == key) {
                return mid;  // element found
            }
            else if (arr[mid] < key) {
                low = mid + 1;  // search in right half
            }
            else {
                high = mid - 1; // search in left half
            }
        }

        return -1; // not found
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int size = sc.nextInt();
        int[] arr = new int[size];

        System.out.println("Enter elements in sorted order:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter element to search: ");
        int key = sc.nextInt();

        // Call binary search method
        int index = binarySearch(arr, key);

        if (index != -1) {
            System.out.println("Element found at index: " + index);
        } else {
            System.out.println("Element not found");
        }
    }
}
