//5
//4 4
//3 3 3
//2 2 2 2
//1 1 1 1 1
public class Numbers {

    public static void main(String[] args) {
	    Numbers nb = new Numbers();
		nb.printnum();
		}
	
	     void printnum() {
		 for(int row= 5; row>=1; row--) {
			 for( int col=5; col>=row; col--) {
				 System.out.print(row+" ");
			 }
			 System.out.println();
		 }
	}
	
}
