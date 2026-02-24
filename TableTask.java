public class TableTask {

    public static void main(String[] args) {
        TableTask tp = new TableTask();
        tp.print3();
       System.out.println();
       tp.print5();
		System.out.println();
        tp.print8();
		System.out.println();
        tp.print4();
        System.out.println();
        tp.print5();
		System.out.println();
        tp.print6();
		System.out.println();
        tp.print7();
		System.out.println();
        tp.print9();
        System.out.println();
        tp.print10();
		System.out.println();
        tp.print11();
		System.out.println();
        tp.print12();
		
    }
//3 6 9 12 15
//18 21 24 27 30
    void print3() {
        int num = 3;
        for (int row = 1; row <= 2; row++) {
            for (int col = 1; col <= 5; col++) {
                System.out.print(num + " ");
                num += 3;
          }
            System.out.println();
      }
  }
//5 10 15 20 25
//30 35 40 45 50
    void print5() {
        int num = 5;
        for (int row = 1; row <= 2; row++) {
            for (int col = 1; col <= 5; col++) {
                System.out.print(num + " ");
                num += 5;
           }
            System.out.println();
       }
 }
 //8 16 24 32 40
 //48 56 64 72 80
    void print8() {
		int num = 8;
		for (int row = 1; row <= 2; row++) {
			for(int col= 1; col <=5; col++) {
				System.out.print(num + " ");
				num += 8;
			}
			System.out.println();
		}
	}
//4 8 12 16 20
//24 28 32 36 40
    void print4() {
		int num = 4;
		for (int row = 1; row <= 2; row++) {
			for(int col= 1; col <=5; col++) {
				System.out.print(num + " ");
				num += 4;
			}
			System.out.println();
		}
	}
//6 12 18 24 30
//36 42 48 54 60
    void print6() {
		int num = 6;
		for (int row = 1; row <= 2; row++) {
			for(int col= 1; col <=5; col++) {
				System.out.print(num + " ");
				num += 6;
			}
			System.out.println();
		}
	}
//7 14 21 28 35
//42 49 56 63 70
    void print7() {
		int num = 7;
		for (int row = 1; row <= 2; row++) {
			for(int col= 1; col <=5; col++) {
				System.out.print(num + " ");
				num += 7;
			}
			System.out.println();
		}
	}
//9 18 27 36 45
//54 63 72 81 90
    void print9() {
		int num = 9;
		for (int row = 1; row <= 2; row++) {
			for(int col= 1; col <=5; col++) {
				System.out.print(num + " ");
				num += 9;
			}
			System.out.println();
		}
	}
//10 20 30 40 50
//60 70 80 90 100
    void print10() {
		int num = 10;
		for (int row = 1; row <= 2; row++) {
			for(int col= 1; col <=5; col++) {
				System.out.print(num + " ");
				num += 10;
			}
			System.out.println();
		}
	}
//11 22 33 44 55
//66 77 88 99 110
	    void print11() {
		int num = 11;
		for (int row = 1; row <= 2; row++) {
			for(int col= 1; col <=5; col++) {
				System.out.print(num + " ");
				num += 11;
			}
			System.out.println();
		}
	}
//12 24 36 48 60
//72 84 96 108 120
    void print12() {
		int num = 12;
		for (int row = 1; row <= 2; row++) {
			for(int col= 1; col <=5; col++) {
				System.out.print(num + " ");
				num += 12;
			}
			System.out.println();
		}
	}
}