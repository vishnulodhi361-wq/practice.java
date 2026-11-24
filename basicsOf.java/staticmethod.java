 
 import java.util.Scanner;

 public class staticmethod {
    static int add( int a, int b){
        System.out.println("the addition is:");
         return a+b;
    }

    static int  multiply( int a, int b){
        System.out.println(" the multiply is:");
        return a*b;
    }

    public static void main(String[] args) {

         Scanner sc = new Scanner(System.in);

         System.out.println("enter a first no:");
          int a = sc.nextInt();

          System.out.println("enter a second no:");
           int b = sc.nextInt();

         System.out.println(staticmethod.add(a,b));
        System.out.println(staticmethod.multiply(a,b));
    }
}
