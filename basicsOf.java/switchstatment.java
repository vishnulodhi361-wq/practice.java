 import java.util.Scanner;
 public class switchstatment {
    public static void main(String[] args){
      Scanner sc = new Scanner(System.in);
      System.out.println("enter a number ");
      int i = sc.nextInt();
      switch (i){
      case 5 :
        System.out.println( " it is 5");
        break;
        case 10:
        System.out.println(" it is 10");
        break;
        case 20:
          System.out.println(" it is 20");
          break;
          default:
            System.out.println("no. is not present");
    } 
}
 }
