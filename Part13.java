import java.util.Scanner;

public class Part13 {
    public static void main(String[] args) {
        ///ask user to enter # or type done, report negative #s, keep repeating until done, print sum of all numbers
        Scanner s = new Scanner(System.in);
        double sum = 0;

        System.out.print("Enter a number or \"done\" to exit: ");
        String userInput = s.nextLine();

        while (!userInput.equals("done")) {
            double userNumber = Double.parseDouble(userInput);
        if (userNumber < 0){
            System.out.println("Number must be positive.");
        } else {
            sum += userNumber;
        }
            System.out.print("Enter a number or \"done\" to exit: ");
            userInput = s.nextLine();
        }

        System.out.print("Sum of total positive numbers entered is: " + sum);

    }
}
