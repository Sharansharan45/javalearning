public class Pattern{ 

public static void main (String[] args){
Pattern no = new Pattern();
//no.print1();
//no.print2();
no.print3();

}
//1 1 1 1 1
public void print1(){
 int i=1;
 while(i<=5){
 System.out.print(1+" ");
 i++;
}
}
//2 2 2 2 2
public void print2(){
	for (int i=1; i<=5; i++){
		System.out.print(1+" ");
}
}
//1 1 1 1 1
//2 2 2 2 2
public void print3() {
  for(int row=1; row<=2; row++){
	  for( int col=1; col<=5; col++){
		  System.out.print(row + " ");
	  }
	   System.out.println();
}
}
}