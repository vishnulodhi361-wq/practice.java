public class nestedcondition {
    public static void main(String[] args) {
        int i = 10;
        if( i < 15){
            System.out.println(" i is smaller then 15");
            if(i<=10) {
                System.out.println(" 15 is greater then i ,"+" i is exactly 10");
            }
        }
    }
}
