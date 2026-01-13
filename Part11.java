public class Part11 {
    public static void main(String[] args) {
        int counter = 1;
        int sum = 0;

        while (counter <= 1000) {
            sum += counter;
            counter ++;
        }

        System.out.println(sum);
    }
}
