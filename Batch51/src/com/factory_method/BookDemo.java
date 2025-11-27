package com.factory_method;

import java.util.Scanner;

public class BookDemo 
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter Book Titile :");
		String title = sc.nextLine();
		
		System.out.print("Enter Book Author Name :");
		String author = sc.nextLine();
		
		Book b1 =  Book.getBookObject(title, author);
		 System.out.println(b1);
		 
		 sc.close();
	}
}
