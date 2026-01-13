public class Arrays2 {
    public static void main(String[] args) {
        int[] bigArray = new int[1000];

       /* for (int i = 0; i < bigArray.length; i++) {
            bigArray [i] = i;
        }

        */
int i = 0;

        while (i < bigArray.length) {
            bigArray[i] = i;
            i++;
        }

        for (int e : bigArray) {
            System.out.println(e);
        }
    }
}
