import java.util.Scanner;

public class Main8 {
    public static void main(String[] args) {

        System.out.println("Name: H.V.Thanmayi");
        System.out.println("USN: 1WN25CS085");
        
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter student email address: ");
        String email = sc.nextLine();

        System.out.println("Length: " + email.length());

        int pos = email.indexOf('@');
        String username = email.substring(0, pos);
        System.out.println("Username: " + username);

        String domain = email.substring(pos + 1);
        System.out.println("Domain: " + domain);

        if (domain.equals("bmsce.ac.in"))
            System.out.println("Belongs to BMSCE");
        else
            System.out.println("Does not belong to BMSCE");

        String lower = email.toLowerCase();
        System.out.println("Lowercase: " + lower);

        System.out.print("Enter prefix: ");
        String prefix = sc.nextLine();

        if (email.startsWith(prefix))
            System.out.println("Email starts with the given prefix");
        else
            System.out.println("Email does not start with the given prefix");

        if (email.endsWith("bmsce.ac.in"))
            System.out.println("Email ends with valid domain");
        else
            System.out.println("Email does not end with valid domain");

        String updated = email.replace(
            "bmsce.ac.in", "cse.bmsce.ac.in"
        );
        System.out.println("Updated Email: " + updated);

        System.out.print("Enter character or sequence to search: ");
        String search = sc.nextLine();

        if (email.contains(search))
            System.out.println("Email contains " + search);
        else
            System.out.println("Email does not contain " + search);

        String trimmed = email.trim();
        System.out.println("Trimmed Email: " + trimmed);

        System.out.print("Enter another email address: ");
        String email2 = sc.nextLine();

        if (email.equalsIgnoreCase(email2))
            System.out.println("Both email addresses are identical");
        else
            System.out.println("Email addresses are different");

        sc.close();
    }
}
