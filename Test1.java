public class Test1 {
    public static void main(String[] args) {

        int rows = 4;

        for (int row = 1; row <= rows; row++) {
            for (int space = rows - row; space >= 1; space--) {
                System.out.print("  ");
            }
            for (int col = 1; col <= row; col++) {
                System.out.print(col + " ");
            }

            System.out.println();
        }
    }
}
