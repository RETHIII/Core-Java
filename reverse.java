import java.util.*;
class reverse{
	static Scanner s = new Scanner(System.in);
	public static void main(String[]args){
		System.out.println("Enter the number: ");
		int num=s.nextInt();
		int rev=0;
		while (num!=0){
			int last = num % 10;
			rev=(rev*10)+last;
			num = num/10;
			System.out.println(rev);
			
		}
	}
}