import java.util.*;

class SecondLargest {
    public static int Largest(int a[]) {
        if (a.length == 0)
            return -1;
        int FL = a[0];
        for (int i = 0; i < a.length; i++) {
            if (FL < a[i])
                FL = a[i];
        }
        return FL;
    }
}
public static void main(String[] agrs) {
    Scanner s = new Scanner(System.in);
    System.out.println("enter the size");
    int size = s.nextInt();
    int a[] = new int[size];
    System.out.println("enter the value");
    for (int i = 0; i < a.length; i++) {
        a[i] = s.nextInt();
    }
    int FL = a[0];
    int SL = 0;
    for (int i = 0; i < a.length; i++) {
        if (FL < a[i]) {
            SL = FL;
            FL = a[i];
        } else if (SL < a[i] && a[i] != FL) {
            SL = a[i];
        }
    }
    System.out.println("first largest no is:" + FL);
    System.out.println("second largest no is:" + SL);
}
