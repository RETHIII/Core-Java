import java.util.*;
class table{
	static Scanner s = new Scanner (System.in);
	public static void main(String[]args){
		System.out.println("enter the num 1:");
		int start=s.nextInt();
		System.out.println("Enter the num 2:");
		int end=s.nextInt();
		System.out.println("enter the table:");
		int table = s.nextInt();
		
		for (int i = start;i<= end;i++){
			System.out.println(table+"*"+ i +"="+i*2);
		}
		
	}
}