public class Demo {
	public static void main(String[] args) {
        Demo obj = new Demo();
        obj.printPattern();                      
    }

    void printPattern() {
// 3 6 9 12
        for (int i = 3; i <= 3; i++) {
            for (int j = 1; j <= 4; j++) {
                System.out.print(i * j + " ");
            }
            System.out.println();
        }
// 4 8 12 16
        for (int i = 4; i <= 4; i++) {
            for (int j = 1; j <= 4; j++) {
                System.out.print(i * j + " ");
            }
            System.out.println();
        }
// 5 10 15 20
        for (int i = 5; i <= 5; i++) {
            for (int j = 1; j <= 4; j++) {
                System.out.print(i * j + " ");
            }
            System.out.println();
        }
// 6 12 18 24
        for (int i = 6; i <= 6; i++) {
            for (int j = 1; j <= 4; j++) {
                System.out.print(i * j + " ");
            }
            System.out.println();
        }
    }

}