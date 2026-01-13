public class Functions2 {
    public static void main(String[] args) {
        System.out.println(fact(5));
    }

    static int fact(int i) {
        if (i < 3) {
            return i;
        } else {
            return i * fact(i - 1);
        }
    }
}
