import java.util.Scanner;

public class Part7 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.print("Enter your name: ");
        String name = s.nextLine();
        System.out.println("Hello, " + name);

        System.out.print("Enter a number: ");
        double firstNumber = Double.parseDouble(s.nextLine());

        System.out.print("Enter a number: ");
        double secondNumber = Double.parseDouble(s.nextLine());

        double sum = firstNumber + secondNumber;
        System.out.println("The sum of the numbers is: " + sum);
    }
}
