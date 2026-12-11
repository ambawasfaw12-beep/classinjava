package folder;
public class Operator{

public static void main(String[] args){
	//this will geive 2  as areminder
	System.out.println(17%5);
	
	//this will also geive -2  as areminder
    System.out.println(-17%5);
	
int a = 5;
int b = a++;   // b gets 5, THEN a becomes 6
int c = ++a;   // a becomes 7 FIRST, then c gets 7

System.out.println( b + "" + c);

//this one will print the sting twice
System.out.println(1 + 10 + "3");

//this will concatinet the number to string
System.out.println("1" + 2 + 3);


//and this will be alphabet thing like first A then it add 1 and take it to the next alphabet letter B
System.out.println((char)('A' + 1));


// this will be change char A in to asky value and add 1 to it 
System.out.println('A' + 1);

int x = 0;
boolean r = (x != 0) && (10 / x > 1);
System.out.println(r);
}
}