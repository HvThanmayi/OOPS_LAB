import java.util.*;
class Student
{
    String USN, Name, Branch;
    double CGPA;
    
    Student(String USN, String Name, String Branch, double CGPA)
    {
        this.USN = USN;
        this.Name = Name;
        this.Branch = Branch;
        this.CGPA = CGPA;
    }
    
    void display()
    {
        System.out.println("USN: " + USN);
        System.out.println("Name: " + Name);
        System.out.println("Branch: " + Branch);
        System.out.println("CGPA: " + CGPA);
        System.out.println();
    }
}

class Placement
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        ArrayList<Student> list = new ArrayList<Student>();
        HashMap<String, Student> map = new HashMap<String, Student>();

        int choice;
        String usn, name, branch;
        double cgpa;
        
        System.out.println("Name: H.V.Thanmayi");
        System.out.println("USN: 1WN25CS085");

        do
        {
            System.out.println("\n--- PLACEMENT REGISTRATION ---");
            System.out.println("1. Register Student");
            System.out.println("2. Search by USN");
            System.out.println("3. Remove Student");
            System.out.println("4. Display All Students");
            System.out.println("5. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch(choice)
            {
                case 1:
                    System.out.print("Enter USN: ");
                    usn = sc.nextLine();

                    if(map.containsKey(usn))
                    {
                        System.out.println("Student already registered!");
                        break;
                    }

                    System.out.print("Enter Name: ");
                    name = sc.nextLine();

                    System.out.print("Enter Branch: ");
                    branch = sc.nextLine();

                    System.out.print("Enter CGPA: ");
                    cgpa = sc.nextDouble();

                    Student s = new Student(usn, name, branch, cgpa);

                    list.add(s);
                    map.put(usn, s);

                    System.out.println("Student registered successfully!");
                    break;

                case 2:
                    System.out.print("Enter USN to search: ");
                    usn = sc.nextLine();

                    if(map.containsKey(usn))
                    {
                        System.out.println("Student Found:");
                        map.get(usn).display();
                    }
                    else
                        System.out.println("Student not found!");
                    break;

                case 3:
                    System.out.print("Enter USN to remove: ");
                    usn = sc.nextLine();

                    if(map.containsKey(usn))
                    {
                        Student temp = map.remove(usn);
                        list.remove(temp);
                        System.out.println("Student removed successfully!");
                    }
                    else
                        System.out.println("Student not found!");
                    break;

                case 4:
                    if(list.isEmpty())
                    {
                        System.out.println("No students registered!");
                    }
                    else
                    {
                        Iterator<Student> it = list.iterator();

                        while(it.hasNext())
                        {
                            Student st = it.next();
                            st.display();
                        }
                    }
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while(choice != 5);

        sc.close();
    }
}
