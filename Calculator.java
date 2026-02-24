public class Calculator{

public static void main(String[] args){
	System.out.println ("welcome to java");
	Calculator cal = new Calculator();
	
	cal.add();
	cal.sub();
	

}

public void add(){
 int a = 10, b = 10;
 System.out.println(a+b);
 }
 
 public static void sub(){
 int a = 10, b = 5;
 System.out.println(a-b);
 }
 
 }