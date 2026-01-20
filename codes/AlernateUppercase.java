//without using built in
//Bangalore
class Q2{
    String s = "bangalore";

    void solu(){
        System.out.println(s);
        char x[] = s.toCharArray();
        for(int i=0; i<x.length; i++){
            if(i%2 == 0){
                char c = x[i];
                System.out.print((char)((int)c - 32)); // convert lowercase to uppercase
            }else{
                char c = x[i];
                System.out.print(c);
            }
        }
        System.out.println();
    }

    void m2(){   
        for(int i = 'A'; i <= 'Z'; i++){
            System.out.println(i + " ASCII " + (char) i );
        }
    }
}

public class AlernateUppercase {
    public static void main(String[] args) {
        Q2 obj = new Q2();   // create object of Q2
        obj.solu();          // call solu()
        //obj.m2();            // call m2()
    }
}
