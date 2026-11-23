 
 import java.util.Scanner;
 public class ifelseifcondition {
   public static void main(String[] args) {
   
    Scanner sc = new Scanner(System.in);

     System.out.println(" enter a number ");
     
     int i = sc.nextInt();

    if( i == 10 ){
       System.out.println("i is 10 ");
    }
    else if(i==15){
        System.out.println(" i is 15 ");
    }
    else if ( i == 17 ){
        System.out.println(" i is 18 ");
    }
    else
        System.out.println("  i is not present ");

    
   } 
}
