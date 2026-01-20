public class ThirdUppercase {
    public static void main(String[] args) {
        String s = "bangalore";
        char x[] = s.toCharArray();
        for(int i=0; i<x.length; i++){
            if(i%3 == 0){
                char c = x[i];
                System.out.print((char)((int)c - 32)); // convert lowercase to uppercase
            }else{
                char c = x[i];
                System.out.print(c);
            }
        }
        System.out.println();
    }
    
}
