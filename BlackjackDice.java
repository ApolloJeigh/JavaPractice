import java.util.Random;
import java.util.Scanner;

public class BlackjackDice {
    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        Random rng = new Random();
        int counter = 0;
        int score = 0;
        //System.out.println(rng.nextInt(10));
        //blackjack dice repeat 5 times print
        System.out.println("Welcome to Dice BlackJack! Type hit or hold.");
        while (counter < 5) {
            counter++;
            int handtotal = rng.nextInt(10) + 1;
            String input = "";
            while (handtotal < 21 && !input.equals("hold")) {
                System.out.println(handtotal);
                input = s.nextLine();
                if (input.equals("hit")) {
                    handtotal += rng.nextInt(10) + 1;
                }
            }
            if (handtotal < 21) {
                System.out.println("You have won " + handtotal + " points");
            } else if (handtotal == 21) {
                System.out.println("Blackjack! You have won " + handtotal + " points");
            } else {
                handtotal = 0;
                System.out.println("No points earned");
            }
            score += handtotal;
        }
        System.out.println("Your final score is: " + score);
    }

}
