public class TablePattern {

    public static void main(String[] args) {
        TablePattern tp = new TablePattern();
        //tp.print3();
       System.out.println();
       //tp.print5();
		System.out.println();
        //tp.print8();
		tp.printnum();
		//tp.printreverse();
		//tp.printno();
		//tp.printzzz();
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
 //48 46 64 72 80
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
//1 2 3 4 5
//1 2 3 4 5
//1 2 3 4 5
//1 2 3 4 5
	void printnum() {
		for (int row=1; row<=3; row++){
	 for (int col=1; col<=5; col++){
		System.out.print(col+" ");
     }
	 System.out.println();
		}
	}
//5 4 3 2 1
//5 4 3 2 1
//5 4 3 2 1
//5 4 3 2 1
//5 4 3 2 1
	void printreverse() {
		for (int row=1; row<=5; row++){
	 for (int col=5; col>=1; col--){
		System.out.print(col+" ");
     }
	 System.out.println();
		}
	}
//5 4 3 2 1
//5 4 3 2
//5 4 3
//5 4
//5
	void printno() {
		for (int row=5; row>=1; row--){
		System.out.print(row+" ");
     }
	 System.out.println();
		for (int row=5; row>=2; row--){
			System.out.print(row+" ");
		}	
	 System.out.println();
		for (int row=5; row>=3; row--){
			System.out.print(row+" ");
		}	
	 System.out.println();
	 		for (int row=5; row>=4; row--){
			System.out.print(row+" ");
		}	
	 System.out.println();
	 		for (int row=5; row>=5; row--){
			System.out.print(row+" ");
		}	
	 System.out.println(); 	 
}
//5
//4 4
//3 3 3
//2 2 2 2
//1 1 1 1 1
     void printzzz() {
		 for(int row= 5; row>=1; row--) {
			 for( int col=5; col>=row; col--) {
				 System.out.print(row+" ");
			 }
			 System.out.println();
		 }
	}
}




