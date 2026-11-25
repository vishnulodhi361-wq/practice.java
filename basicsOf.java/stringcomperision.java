public class stringcomperision {
    public static void main(String [] args){
    String a = "vishnu";
    String b = "vishnu";
    String c = new String("vishnu");
    String d = new String("vishnu");
    //comparision 
     System.out.println(a==b);// compare object address
     System.out.println(a==d);
     System.out.println(c==d);
     System.out.println(a.equals(d));// compare text 
    }
}
