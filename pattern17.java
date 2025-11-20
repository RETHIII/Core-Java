import java.util.*;
class pattern17{
	static Scanner s= new Scanner (System.in);
	public static void main(String []args){
		System.out.println("enter the value: ");
		int n=s.nextInt();
		for (int i=0;i<=n; i++){
			for (int j=0;j<=n-i;j++){
				System.out.print(" ");
			}
				int x=1;
				for (int k=1;k<=i;k++){
					System.out.print(x+ " ");
					x=x*(i-k)/k;				
				}
			System.out.println();
		}
			
	}
}