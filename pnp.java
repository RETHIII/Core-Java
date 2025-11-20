import java.util.*;
class pnp{
	static Scanner s=new Scanner(System.in);
	public static void main(String[]args){
		System.out.println("Enter the number: ");
		int num=s.nextInt();
		int count=0;
		boolean p= true;
		if (num<=1){
			p=false;
		}
		else{
			for (int i = 1;i<=num;i++){
				if (num%i==0){
					count++;
				}
			}
			if ( count==2 && p){
				System.out.println("prime number");
			}else{
				System.out.println("Not a Prime number");
			}
	}	}
}