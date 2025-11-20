import java.util.*;
class test2{
	static Scanner s= new Scanner(System.in);
	public static void main(String [] args){
		System.out.println("Enter the day: ");
		String day = s.nextLine();//Monday
		switch (day)//Monday
		{
			case "Sunday":
			{
				System.out.println("Day 1");
				break;
			}
			case "Monday":
			{
				System.out.println("Day 2");
				
			}
			case "Tuesday":
			{
				System.out.println("Day 3");
				
			}
			case "Wednesday":
			{
				System.out.println("Day 4");
				break;
			}
			case "Thursday":
			{
				System.out.println("Day 5");
				break;
			}
			case "Friday":
			{
				System.out.println("Day 6");
				break;
			}
			case "Saturday":
			{
				System.out.println("Day 7");
				break;
			}
			default:
			{
				System.err.println("Invalid Day");
			}
		}
	}
}