import java.util.*;
class neon{
	static Scanner s= new Scanner(System.in);
	public static void main(String[]args){
		System.out.println("Enter the number: ");
		int n = s.nextInt();
		int square = n*n;
		int sum= 0;
		while (square != 0){
			sum+=square%10;
			square/=10;
		}
		if (sum==n){
			System.out.println("Neon Number");
		}else{
			System.out.println("Not a neon Number");
		}
	}
}