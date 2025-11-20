package hotelapp;
import java.util.*;

// hotel class

class Hotel {
	private String name;
	
	//food items
	private String item1;
	private String item2;
	private String item3;
	
	//food price 
	private int price1;
	private int price2;
	private int price3;
	
	//constructor 
	public Hotel(String name) {
		this.name=name;
	
	
	if (name.equals("KFC")) {
		item1 = "free classic zinger";
		price1 = 150;
		item2 = "peri peri chicken wings";
		price2 = 299;
		item3 = "Smoky Red Chicken rice";
		price3 = 399;
	}
	else if(name.equals("la pino pizza")){
		item1 = "BBQ Chicken pizza";
		price1 = 129;
		item2 = "Margherita pizza";
		price2 = 162;
		item3 = "Lovers Bite Pizza";
		price3 = 207;
	}
	else if(name.equals("Guntur karam")) {
		item1 = "Gnntur Chicken biriyani";
		price1 = 299;
		item2 = "Rayalaseema Chicken Biriyani";
		price2 = 339;
		item3 = "gongura paneer Biriyani";
		price3 = 269;
	}
	else if(name.equals("Dindigul Thalappakatti")) {
		item1 = "Thalappakatti chicken priyani";
		price1 = 339;
		item2 = "Ceylon parotta";
		price2 = 159;
		item3 = "Single pasanga Mutton Kola biriyani";
		price3 = 199;
	}
	}
	
	//getter method
	public String getName() {
		return name;
	}
	
	public void showMenu() {
		System.out.println("Menu");
		System.out.println("1. "+ item1 + "- Rs." + price1);
		System.out.println("2. "+ item2 + "- Rs." + price2);
		System.out.println("3. "+ item3 + "- Rs." + price3);
		System.out.println("4. Exit the Menu");
		
	}
	
	public int getPrice(int choice) {
		if(choice ==1) 
			return price1;
		else if (choice == 2) 
			return price2;
		else 
			return price3;
	}
}

//order class

class order{
	//instance variable 
	private int price, quantity;
	
	//setter method 
	public void setOrder(int price, int quantity) {
		this.price= price;
		this.quantity = quantity;
	}
	public int getTotal() {
		return price * quantity; 
	}
}

// otp Generation
class OTPGenerator{
	public int generateOTP() {
		Random rand = new Random();
		return 100000 + rand.nextInt(999999); // 6 digit otp will generate
	}
}

//payment class

class Payment {
	private String method;
	private int amount;
	
	//object creation
	OTPGenerator otpGen = new OTPGenerator();
	//setter method
	public Payment(String method, int amount) {
		this.method=method;
		this.amount = amount;
	}
	public boolean verifyOTP() {
		int generatedOTP = otpGen.generateOTP();
		System.out.println("\n your OTP is: "+generatedOTP);
		
		//only 3 attempts 
		int attempts = 0;
		while (attempts < 3) {
			System.out.print("Enter OTP: ");
			int userOTP = main.s.nextInt();
			
			//checks the otp correct or not
			if(userOTP == generatedOTP) {
				//if correct
				System.out.println("Payment Successfull");
				System.out.println("Order Placed Successfully ");
				return true;
			}
			//if wrong 
			attempts++;
			System.out.println("Wrong OTP! Attempts left: " + (3 - attempts));
		}
		System.out.println("Payment Failed and Amount Refunded! \n");
		return false;
	}
}
public class main {
	static Scanner s = new Scanner (System.in);
	public static void main(String []args) {
		System.out.println("Welcome to Hotel App");
		
		while(true) {
			System.out.println("\n Select the hotel: ");
			System.out.println("1. KFC");
			System.out.println("2. la pino pizza");
			System.out.println("3. Guntur karam");
			System.out.println("4. Dindigul Thalappakatti ");
			System.out.println("5. Exit");
		
		// if user choice is 5 exit from the program
		int hotelChoice =s.nextInt();
		if(hotelChoice == 5) {
		    System.out.println("Thank you for using the Hotel App! Goodbye");
		    System.exit(0);   // stops entire program
		}

		//the Hotel constructor which sets that hotel's menu items/prices
		Hotel h= null;
		switch(hotelChoice) {
		case 1 : h = new Hotel("KFC");
		break;
		case 2 : h = new Hotel("la pino pizza");
		break;
		case 3 : h = new Hotel("Guntur karam");
		break;
		case 4 : h = new Hotel("Dindigul Thalappakatti");
		break;
		default: continue;
		}
		
		System.out.println("\nWelcome to " + h.getName());
		System.out.println("1. Continue\n2. Back");
		if(s.nextInt() == 2) 
			continue;

		//show menu and price details
		h.showMenu();
		int item = s.nextInt();
		if(item == 4) 
			continue;
		
		int price = h.getPrice(item);
		System.out.println("Enter Quantity (1-10): ");
		int qty = s.nextInt();
		order o = new order();
		o.setOrder(price, qty);
		int bill = o.getTotal();
		
		//payment GateWay
		System.out.println("\n Select Payment Method: ");
		System.out.println("1. Credit Card");
		System.out.println("2. Debit Card");
		System.out.println("3. UPI");
		System.out.println("4. Net Banking");
		System.out.println("5. Exit");
		
		//payment method 
		int pm = s.nextInt();
		if(pm == 5)
			continue; //go back to hotel selection
		
		// initialized pannalana error so to aviod error we use empty space 
		String method = "";
		switch (pm) {
		case 1: method="Credit Card";
		break;
		case 2: method="Debit Card";
		break;
		case 3: method="UPI";
		break;
		case 4: method="Net Banking";
		break;
		}
		
		System.out.println("\n Selected: "+method);
		System.out.println("Amount to pay: Rs: " + bill);
		
		Payment p = new Payment(method, bill);
		boolean success = p.verifyOTP();
		
		if(success) {
			System.out.println("Thank you for your order! Enjoy your meal \n");
			break;
		}
	 }
		
   }
}
