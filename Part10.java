import java.util.Scanner;

public class Part10 {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);

        System.out.println("Type \"exit\" to exit.");

        while (!s.nextLine().equals("exit")) {
            System.out.println("Type \"exit\" to exit.");
        }
    }
}
