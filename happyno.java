import java.util.*;
class happyno{
	static Scanner s = new Scanner(System.in);
	public static void main(String []args){
		int num=s.nextInt();
		int sum= 0;
		while(num!=1 && num!=4){
			while(num !=0){
				int last = num%10;
				int sq=last*last;
				sum+=sq;
				num/=10;
			}
			num=sum;
			if(num==1){
				System.out.println("Happy Number");
			}
			else{
				System.out.println("Sad Number");
			}
		}
	}
}