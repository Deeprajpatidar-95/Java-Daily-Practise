package elc;

import java.util.Scanner;

import blc.Hotel;

public class HotelBooking 
{

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter custumer name :");
		String name = sc.nextLine();
		
		System.out.print("Enter Hotel name : ");
		String hName = sc.nextLine();
		
		System.out.print("Enter Room rate :");
		double rate = Double.parseDouble(sc.nextLine());
		
		System.out.print("Enter day stayed :");
		int day = Integer.parseInt(sc.nextLine());
		
		
		
		System.out.println("Custumer name : "+name);
		System.out.println("Hotel Name : "+hName);
		System.out.println("Room rate(per day) is :"+rate);
		System.out.println("Day stayed is :"+day);
		System.out.println("Total amount "+Hotel.calulateTotalAmount(day, rate));
		System.out.println("Amount After Discount :"+Hotel.calculateDiscountAmount(day,Hotel.calulateTotalAmount(day, rate)));
        sc.close();
	}

}
