public class Arrays1 {
    public static void main(String[] args) {
        double[] scores = {0, 1, 2, 3, 8};

        double sum = 0;
        for (double s : scores) {
            sum += s;
        }

        System.out.println(sum / scores.length);
        System.out.println(scores[2]);
        scores [2] = 9;
        System.out.println(scores[2]);
    }
}
