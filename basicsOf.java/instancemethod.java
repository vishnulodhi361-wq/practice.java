public class instancemethod {
    public void printmsg(){
        System.out.println("hello java world");
    }
    public static void main(String[] args) {
         instancemethod obj  = new instancemethod(); // 
         obj.printmsg();
    }
}
