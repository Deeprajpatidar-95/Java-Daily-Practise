package com.array;

import java.util.Scanner;

class Book
{
	String title;
	String author;	
}

public class BookDemo 
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Size of Book Object :");
		int size = Integer.parseInt(sc.nextLine());
		
		Book b1[] = new Book[size];
		for(int i=0; i<b1.length; i++)
		{
			b1[i] = new Book();
			System.out.print("Enter Book title :");
			b1[i].title = sc.nextLine();
			
			System.out.print("Enter Bool Author :");
		    b1[i].author = sc.nextLine();
			
		}
		int index = 0;
		while(index<b1.length)
		{
			System.out.println();
			System.out.print(b1[index].title);
			System.out.print(" By ");
			System.out.println(b1[index].author);
			index++;
		}
		sc.close();
	}
}

