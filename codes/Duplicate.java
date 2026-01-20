import java.util.*;

public class Duplicate {
    public static int Dup(int a[]) {
        for (int i = 0; i < a.length; i++) {
            int count = 0;
            for (int j = i + 1; j < a.length; j++) {
                if (a[i] == a[j])
                    count++;
            }
            if (count == 1) {
                System.out.println("Duplicate Element: " + a[i]);
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the size of the array:");
        int size = s.nextInt();
        int a[] = new int[size];
        System.out.println("Enter the elements of the array:");
        for (int i = 0; i < size; i++) {
            a[i] = s.nextInt();
        }
        Dup(a);
    }
}