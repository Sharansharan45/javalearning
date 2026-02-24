public class ArrayLearn {

 public static void main (String[] args) {
    ArrayLearn al = new ArrayLearn();
	//al.findlength();
	//al.findname();
	//al.findmaths();
	//al.findmaths1();
	//al.swap();
	//al.ascendingSort();
	al.descendingSort();
 }
 public void findlength(){
 int[] no = {10,20,30,40,50};
  for(int i=0; i<no.length; i++){
   System.out.print(no[i]+" ");
 }
}
public void findname() {
	String[] name = {"rohit", "kholi", "bumrah", "hardik", "rahul"};
	 for(int i=0; i<name.length; i++){
   System.out.print(name[i]+" ");
 }
}
public void findmaths() {
	int[] num = {15,35,55,75,95};
	 int max = num[0];
	 for(int i=1; i<num.length;i++){
		 if(num[i]>max) {
			 max = num[i];
		 }
	 }
	 System.out.println("maximum number" + max);
}
public void findmaths1() {
	int[] num = {15,35,55,3,-75,95};
	 int min = num[0];
	 for(int i=1; i<num.length;i++){
		 if(num[i]<min) {
			 min = num[i];
		 }
	 }
	 System.out.println("minimum number" + min);
}
public void swap() {
	int a = 10;
	int b = 15;
int temp;
  temp = a;
  a = b;
  b = temp;
  
	System.out.println(a);
	System.out.println(b);
}
public void ascendingSort() {
	int[] num ={5,2,8,1,9};
	for(int i=0; i<num.length; i++){
		for(int j = i+1; j<num.length; j++) {
			if(num[i]>num[j]){
				int temp = num[i];  //temp=5
			     num[i] = num[j];   //[i]=2
				 num[j] = temp;     //[j]=5
		}
	}
}
	System.out.println("number in ascending order");
	 for(int ascending : num){
		 System.out.println(ascending);
}
}
public void descendingSort() {
	int[] num ={5,2,8,1,9};
	for(int i=0; i<num.length; i++){
		for(int j = i+1; j<num.length; j++) {
			if(num[i]<num[j]){
				int temp = num[i];  
			     num[i] = num[j];   
				 num[j] = temp;     
		}
	}
}
	System.out.println("number in descending order");
	 for(int descending : num){
		 System.out.println(descending);
}
}

}			  
