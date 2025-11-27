package com.factory_method;

import java.util.Scanner;

public class HouseFactoryDemo 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Book id :");
		int bookId = Integer.parseInt(sc.nextLine());
		
		System.out.print("Enter Book Title :");
		String bookTitle = sc.nextLine();
		
		System.out.print("Enter Book Price :");
		double bookPrice = Double.parseDouble(sc.nextLine());
		
		HouseFactory h1 =  HouseFactory.getBookObject(bookId, bookTitle, bookPrice);
		System.out.println();
		
		 h1.displayData();
		 
		 System.out.println();
		System.out.println("After Discount :"+h1.getDiscountedPrice());
		sc.close();
	}
}
