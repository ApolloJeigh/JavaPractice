public class Part12 {
    public static void main(String[] args) {
        // Challenge: Find the sum of all the even Fibonacci numbers below 4000000
        int previous = 0;
        int current = 1;
        int next = 0;
        int sum = 0;

        while (current <= 4000000) {

            next = current + previous;
            previous = current;
            current = next;

            if (next % 2 == 0) {
                sum += next;
            }
        }
        System.out.println(sum);
    }
}
