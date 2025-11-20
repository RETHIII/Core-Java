import java.util.*;
class factor{
	static Scanner s = new Scanner(System.in);
	public static void main(String [] args){
		System.out.println("enter the value: ");
		int b = s.nextInt();
		for (int i = 1;i<=b;i++){
			if (b%i==0){
				System.out.println(i);
			}
		}
	
	}


}