import java.util.*;
class armstrong{
	static Scanner s = new Scanner(System.in);
	public static void main(String[]args){
		System.out.println("Enter the number: ");
		int num=s.nextInt();
		int temp=num;
		int sum=0;
		while (num !=0){
			int a = num %10;
			sum = sum+(a*a*a);
			num = num/10;
		}
		if(sum==temp){
			System.out.println("Armstrong");
		}
		else{
			System.out.println("Not a Armstrong number");
		}
	}
}