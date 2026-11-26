class Student {
  int rno;
  String name;

  Student(int rno, String name) {
    this.rno = rno;
    this.name = name;
  }
}

public class StudentID {
  public static void main(String[] args) {

    Student[] arr = new Student[3];

    arr[0] = new Student(1, "vishnu ");
    arr[1] = new Student(2, "rajat");
    arr[2] = new Student(3, "kartik");

    for (Student s : arr) {
      System.out.println(s.rno + "  " + s.name);
    }

  }
}
