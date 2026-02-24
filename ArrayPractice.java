public class ArrayPractice {


 public static void main (String[] args) {
  ArrayPractice ap = new ArrayPractice();
  //ap.printnumber();
  //ap.printevennumber();
  //ap.printoddnumber();
  ap.printmultiplicaticationof5();
 
 }
public void printnumber(){
int[] no = {10,20,30,40,50,60,70,80,90,100,110,120,130,140,150,160};
//index      0  1  2  3  4  5  6  7  8  9   10  11  12  13  14  15

/*System.out.print(no[0]+" ");
System.out.print(no[1]+" ");
System.out.print(no[2]+" ");
System.out.print(no[3]+" ");
System.out.print(no[4]+" ");
System.out.print(no[5]+" ");
System.out.print(no[6]+" ");
System.out.print(no[7]+" ");
System.out.print(no[8]+" ");
System.out.print(no[9]+" ");*/

for(int i=0; i<no.length; i++){
	System.out.print(no[i]+" ");
}

}

public void printevennumber(){
int[] no = {10,16,20,25,30,35,40,45,50,55,60,65,70,75,80,85,90,95,100};
//index      0  1  2  3  4  5  6  7  8  9 10 11 12 13 14 15 16 17 18


for(int i=0; i<no.length; i++){
	if(no[i]%2==0){
	System.out.print(no[i]+" ");	
	}
	
}

}
public void printoddnumber() {

    int[] no = {10,16,20,25,30,35,40,45,50,55,60,65,70,75,80,85,90,95,100};

    for(int i = 0; i < no.length; i++) {
        if(no[i] % 2 != 0) {   
            System.out.print(no[i] + " ");
        }
    }
}
public void printmultiplicaticationof5() {

    int[] no = {10,12,18,16,20,25,30,32,33,35,40,45,50,55,57,59,60,65,70,75,76,77,80,85,90,95,96,97,98,99,100};

    for(int i = 0; i < no.length; i++) {
        if(no[i] % 5 == 0) {  
            System.out.print(no[i] + " ");
        }
    }
}


 }