package com.elc;

import java.util.Scanner;

import com.blc.Book;

public class BookDemo 
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Book Title :");
		String title = sc.nextLine();
		
		System.out.print("Enter Author Name :");
		String author = sc.nextLine();

		System.out.print("Enter Book Price :");
		double price = Double.parseDouble(sc.nextLine());
		
		Book hindi = new Book(title, author, price);
		System.out.println(hindi);
		hindi.applyDiscount(price);
		sc.close();
	}
}
