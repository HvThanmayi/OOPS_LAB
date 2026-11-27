import java.util.Scanner;

class Student {
    private String usn;
    private String name;

    public void accept(Scanner input) {
        System.out.print("Enter USN: ");
        usn = input.nextLine();

        System.out.print("Enter name: ");
        name = input.nextLine();
    }

    public void display() {
        System.out.println("USN: " + usn + ", Name: " + name);
    }
}

public class Main1 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Number of students: ");
        int count = Integer.parseInt(input.nextLine());

        Student[] students = new Student[count];

        for (int i = 0; i < count; i++) {
            System.out.println("Student " + (i + 1));
            students[i] = new Student();
            students[i].accept(input);
        }

        System.out.println("\nStudent details:");
        for (Student student : students) {
            student.display();
        }

        input.close();
    }
}