package com.deep.elc;

import java.util.Scanner;

import com.deep.blc.Hotel;

public class HotelBookingApp 
{

	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter customer name : ");
		String name = sc.nextLine();
		System.out.print("Enter Hotel name : ");
		String hotelName = sc.nextLine();
		System.out.print("Enter room rate per day : ");
		double rate = Double.parseDouble(sc.nextLine());
		System.out.print("Enter number of day stayed : ");
		int day = Integer.parseInt(sc.nextLine());
		
		
		System.out.println("------HOTEL BOOKING SUMMARY------");
		System.out.println("Custumer name : "+name);
		System.out.println("Hotel name : "+hotelName);
		System.out.println("Room rate per day : "+rate);
		System.out.println("Days Stayed : "+day);
		System.out.println("Total amount : "+Hotel.calculateTotalAmount(day, rate));
		System.out.println("After discount : "+Hotel.calculateDiscountedAmount(day, Hotel.calculateTotalAmount(day, rate)));
		sc.close();
	}

}
