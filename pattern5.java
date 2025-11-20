import java.util.*;
class pattern5{
	static Scanner s = new Scanner (System.in);
	public static void main(String []args){
		System.out.println("Enter the value: ");
		int n=s.nextInt();
		for (int i=0;i<n;i++){
			for(int j=0;j<n;j++){
				if(i<=j && i+j>=n-1){
					System.out.print(" * ");
				}
				else{
					System.out.print("   ");
				}
			}
			System.out.println();
		}
	}
}