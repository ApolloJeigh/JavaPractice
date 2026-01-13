import java.util.Scanner;

public class Part9 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Enter password: ");
        String password = s.nextLine();

        if (password.equals("prodigious")) {
            System.out.println("Access Granted");
        } else if (!password.toLowerCase().equals(password)) {
            System.out.println("Password is all lower case.");
        } else if (password.equals("tentomon")) {
            System.out.println("I love that guy, but no.");
        } else {
            System.out.println("Access Denied");
        }
    }
}
