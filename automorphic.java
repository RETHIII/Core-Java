import java.util.*;
class automorphic{
	static Scanner s = new Scanner (System.in);
	public static void main(String[]args){
		System.out.println("enter the number: ");
		int n=s.nextInt();
		int square=n*n;
		int num = n;
		boolean p=true;
		while(num!=0){
			if (num%10 != square %10){
				p=false;
				break;
			}
			num/=10;
			square/=10;
		}
		if (p){
			System.out.println("Automorphic number");
		}
		else{
			System.out.println("Not a Automorphic Number");
		}
	}
}