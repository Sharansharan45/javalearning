public class Looping {
public static void main (String[] args){

Looping lo = new Looping();
lo.thirdTable();
lo.fourthTable();
lo.fifthTable();
lo.sixthTable();
lo.seventhTable();
lo.eighthTable();
lo.ninethTable();
lo.tenthTable();
lo.eleventhTable();
lo.twelvethTable();
}
//3
//6
//9
//12
//15
//18
//21
//24
//27
3//0
 public void thirdTable() { 
    for (int i=3; i<=30; i+=3){
	System.out.println(i);
	}
 }
 
 public void fourthTable() {
	 for (int i=4; i<=40; i+=4){
	 System.out.println(i);
	 }
	 System.out.println();
 }
 public void fifthTable() {
	 for (int i=5; i<=50; i+=5){
		 System.out.println(i);
	 }
	  System.out.println();
 }
 public void sixthTable() {
     for (int i=6; i<=60; i+=6){
         System.out.println(i);
	 }
	  System.out.println();
}
public void seventhTable() {
	for (int i=7; i<=70; i+=7){
		System.out.println(i);
	}
	 System.out.println();
}
public void eighthTable() {
	for (int i=8; i<=80; i+=8){
		System.out.println(i);
	}
	 System.out.println();
}
public void ninethTable() {
	for(int i=9; i<=90; i+=9){
		System.out.println(i);
	}
	 System.out.println();
}
public void tenthTable(){
	for(int i=10; i<=100; i+=10){
		System.out.println(i);
	}
	 System.out.println();
}
public void eleventhTable(){
	for(int i=11; i<=111; i+=11){
		System.out.println(i);
	}
	 System.out.println();
}
public void twelvethTable(){
	for(int i=12; i<=120; i+=12){
		System.out.println(i);
	}
	 System.out.println();
}
}