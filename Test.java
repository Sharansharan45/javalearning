public class Test {
public static void main(String args[])
    {
        int n = 4;
        printPattern(n);
    }
    public static void printPattern(int n)
    {
        int i, j;

        for (i = n; i >= 1; i--) {
            for (j = 1; j < i; j++) {
                System.out.print(" ");
            }
            for (j = 0; j <= n - i; j++) {
                System.out.print("1");
            }

            System.out.println();
        }
    }

}