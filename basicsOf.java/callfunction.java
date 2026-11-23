public class callfunction {
    static void c(){
        System.out.println("in method c ");
    }
    static void b(){
        c();
        System.out.println("in method b ");
    }
    static void a(){
        b();
        System.out.println("in method a ");
    }
    public static void main(String[] args) {
        a();
    }
    


}
