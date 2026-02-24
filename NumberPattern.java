public class NumberPattern{ 

public static void main (String[] args){
NumberPattern np = new NumberPattern();
np.print1();
System.out.println();
np.print2();
}
//1 2 3 4 5
//1 2 3 4 5
//1 2 3 4 5
//1 2 3 4 5
//1 2 3 4 5
public void print1(){
	for (int row=1; row<=5; row++){
	 for (int col=1; col<=5; col++){
		System.out.print(col+" ");
     }
	 System.out.println();
	
 }
}
//1 1 1 1 1
//2 2 2 2 2
//3 3 3 3 3
//4 4 4 4 4
//5 5 5 5 5
public void print2(){
	for (int row=1; row<=5; row++){
	 for (int col=1; col<=5; col++){
		System.out.print(row+" ");
     }
	 System.out.println();
	
 }
}
}