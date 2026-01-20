import java.util.*;
public class TwoSum {
    public static int Pair(int a[], int sum){
        if(a.length<2 || a.length==0){
                return -1;
            }
            Arrays.sort(a);
            int res=a[0]+a[1];
            if(res<sum){
                return a[0]*a[1];
            }
            return 0;
        }
   
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int size = s.nextInt();
        int a[] = new int[size];
        System.out.println("Enter the elements of the array:");
        for(int i=0; i<size; i++){
            a[i] = s.nextInt();
        }
        System.out.println("Enter the sum:");
        int sum = s.nextInt();
        
        System.out.println(Pair(a,sum));
        
    }
}

// If n < 2 (including when the array is empty), output -1
// Find the two smallest elements in the array → call them x and y
// Compute res = x + y
// If res < sum, output the product of the pair → x * y
// Otherwise, output 0
