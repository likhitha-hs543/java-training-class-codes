//add second largest number from even block and second smallest number from odd block
public class OddEven {
    private static void printOddEvenPosition(int[] arr) {
        int ep[] = new int[arr.length];
        int op[] = new int[arr.length];
        
        for(int i=0; i<arr.length; i++){
            if(i%2==0){
                ep[i] = arr[i];
            }
            else{
                    op[i] = arr[i];
                }
        }
    }
    private static int Add(int[] arr) {
        int secondLargestEven = arr[1];
        int secondSmallestOdd = arr[arr.length - 1];
        for (int i = 0; i < arr.length; i++) {
            if (i % 2 == 0) {
                if (arr[i] > secondLargestEven) {
                    secondLargestEven = arr[i];
                }
            } else {
                if (arr[i] < secondSmallestOdd) {
                    secondSmallestOdd = arr[i];
                }
            }
        }
        return secondLargestEven + secondSmallestOdd;
    }
}
