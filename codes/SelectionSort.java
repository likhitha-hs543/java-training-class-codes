
import java.util.*;
public class SelectionSort {
    public static void main(String args[]){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int size = s.nextInt();
        int arr[] = new int[size];
        System.out.println("Enter the elements:");
        for(int i = 0; i<arr.length; i++){
            arr[i] = s.nextInt();
        }
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]>arr[j]){
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }
            }
        }
        System.out.println("Ascending order:");
        for(int i=0; i <arr.length; i++){
            System.out.print(arr[i] + " ");
        }
        System.out.println("Descending order:");
        for(int i=arr.length-1; i>=0 ;i--){
            System.out.print(arr[i] + " ");
        }
        System.out.println("First Largest Number: " + arr[arr.length-1]);
        System.out.println("First Smallest Number: " + arr[0]);
        System.out.println("Second Largest Number: " + arr[arr.length-2]);
        System.out.println("Second Smallest Number: " + arr[1]);
    }
}
