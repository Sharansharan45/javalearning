//1              
//1 2
//1 2 3
//1 2 3 4
//1 2 3 4 5
public class Num {
	public static void main(String[] args) {
		Num no = new Num();
        no.printnum();
	}
		
	void printnum() {
		 for(int row= 1; row<=5; row++) {
			 for( int col=1; col<=row; col++) {
				 System.out.print(col+" ");
			 }
			 System.out.println();
            }
        }	
}
