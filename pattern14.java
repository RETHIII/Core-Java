import java.util.*;
class pattern14{
	static Scanner s= new Scanner (System.in);
	public static void main(String []args){
		System.out.println("enter the value: ");
		int n=s.nextInt();
		for (int i=0;i<n; i++){
			for (int j=0;j<n;j++){
				if(i>=j){
					if ((i+j)%2==0){
						System.out.print(1+" ");
					}else{
						System.out.print(0+" ");
					}
				}else{
					System.out.print(" ");
				}
			}
				System.out.println();
		}
			
	}
}