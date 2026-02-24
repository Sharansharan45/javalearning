public class StringDemo{

public static void main(String[] args){
StringDemo sd = new StringDemo();
//sd.printName();
//sd.reversePrint();
//sd.findLetter();
sd.countVowels();

}

public void printName(){

String name = "batman";
//             012345
for(int i = 0; i < name.length(); i++){
System.out.println(name.charAt(5));
}

}

public void reversePrint(){
String name = "batman";
//             012345
for(int i = name.length() -1 ; i >= 0; i--){
System.out.print(name.charAt(i) + " ");  //namtab
}		
}

public void findLetter(){
String name = "donaldduck";
char key = 'd';	
int count = 0;

for(int i = 0; i < name.length(); i++){
char ch = name.charAt(i);  //ch = d
if(key == ch){ //d == o
	count++;
}
}
System.out.println(count + " times d present");	
}
public void countVowels(){
	String str = "program";
	int count = 0;
	
	for(int i = 0; i < str.length(); i++){
		char c = str.charAt(i);
		if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u'){
			System.out.println(c + " ");
			count++;
		}	
	}
	System.out.println("total vowels : " + count);
}

}