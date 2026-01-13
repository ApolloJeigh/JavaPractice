public class MultiplicationTable {
    public static void main(String[] args) {

        int[][] multable = new int[3][3];

        for (int i = 0; i < multable.length; i++) {
            for (int j = 0; j < multable[0].length; j++) {
                multable[i][j] = (i + 1) * (j + 1);
            }
        }

        for (int i = 0; i < multable.length; i++) {
            System.out.println();
            for (int j = 0; j < multable[0].length; j++) {
                System.out.print(multable[i][j] + " ");
            }
        }


    }
}
