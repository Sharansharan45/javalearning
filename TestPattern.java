public class TestPattern {
	public static void main(String[] args) {
		TestPattern no = new TestPattern();
        //no.printnum();
		System.out.println();
		no.printnumb();
	}
		
	void printnum() {
		for(int row= 1; row<=5; row++) {
			for( int col=1; col<=row; col++) {
				System.out.print(col+" ");
			 }
			System.out.println();
            }
        }
		//5 10 15 20
        //25 30 35
        //40 45
        //50
	void printnumb() {
		int num = 5;
		for(int row=4; row>=0;row--) {
			for(int col=1; col<=row; col++) {
				System.out.print(num+" ");
				num+=5;
			 }
			System.out.println();
            }
        }				
}