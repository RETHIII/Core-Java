import java.util.*;
class fact{
	static Scanner s= new Scanner(System.in);
	public static void main(String [] args){
		System.out.println("Enter the value: ");
		int a = s.nextInt();
		int fact=1;
		for(int i=1; i<=a; i++){
			fact*=i;
			System.out.println(fact);
		}
	}
	
	
}