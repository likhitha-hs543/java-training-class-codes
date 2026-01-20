import java.util.*;
public class SL2 {
    public static void main(String args[]){
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the size of array:");
        int size = s.nextInt();
        int a[] = new int[size];
        System.out.println("Enter the elements:");
        for(int i=0;i<size;i++){
            a[i] = s.nextInt();
        }
        int FL = a[0];
        int SL = a[1];
        if(FL<SL){
            FL = a[1];
            SL = a[0];
        }
        for(int i=0;i<size;i++){
            if(SL<a[i]){
               if(FL<a[i]){
                   SL = FL;
                   FL = a[i];
               }
               else if(SL<a[i] && a[i]!=FL){
                   SL = a[i];
               }
            }
        }
        System.out.println("First Largest: " + FL);
        System.out.println("Second Largest: " + SL);
    }
    
}
