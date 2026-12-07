import java.util.Scanner;
enum Result{
   PASS,FAIL,ABSENT
}

class Student
{
  String usn,name;
  Integer marks;
  Result status;
  Student(String usn,String name,int marks)
  {
    this.usn=usn;
    this.name=name;
    this.marks=marks;
    if(marks==-1)
      status=Result.ABSENT;
    else if(marks>=40)
      status=Result.PASS;
    else
      status=Result.FAIL;
  }
  void display()
  {
    int m=marks;
    System.out.println("USN: "+usn);
    System.out.println("Name: "+name);
    System.out.println("Marks: "+m);
    System.out.println("Status: "+status);
  }
}

public class Main10
{
  public static void main(String[] args)
  {
    Scanner sc=new Scanner(System.in);
    System.out.print("Enter USN: ");
    String usn=sc.nextLine();
    System.out.print("Enter Name: ");
    String name=sc.nextLine();
    System.out.print("Enter Marks: ");
    int marks=sc.nextInt();
    Student s = new Student(usn,name,marks);
    System.out.println("\nDISPLAYING STUDENT DETAILS:");
    s.display();
    sc.close();
  }
}
