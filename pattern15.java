import java.util.*;
class pattern15{
	static Scanner s= new Scanner (System.in);
	public static void main(String []args){
		System.out.println("enter the value: ");
		int n=s.nextInt();
		int a=1;
		for (int i=0;i<n; i++){
			for (int j=0;j<n;j++){
				if(i+j<=n-1){
					System.out.print(a++ +" ");
				}else{
					System.out.print(" ");
				}
			}
			System.out.println();
			a=1;
		}
			
	}
}