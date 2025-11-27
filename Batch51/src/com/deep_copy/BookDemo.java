package com.deep_copy;

import java.util.Scanner;

public class BookDemo
{
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter book ID :");
		int bookId = Integer.parseInt(sc.nextLine());
		
		System.out.print("Enter book Name :");
		String bookName = sc.nextLine();
		
		System.out.print("Enter book Price :");
		double bookPrice = Double.parseDouble(sc.nextLine());
		
		Book b1 = new Book();
		Book b2 = new Book(bookId, bookName, bookPrice);
		
		b1.setId(bookId);
		b1.setName(bookName);
		b1.setPrice(bookPrice);
		
		
		System.out.println("Book 1 :"+b1);
		System.out.println("Book 2 :"+b2);
	
		
		System.out.print("Enter book ID :");
		int bookI = Integer.parseInt(sc.nextLine());
		
		System.out.print("Enter book Name :");
		String bookN = sc.nextLine();
		
		System.out.print("Enter book Price :");
		double bookP = Double.parseDouble(sc.nextLine());
		
		b2.setId(bookI);
		b2.setName(bookN);
		b2.setPrice(bookP);
		
		System.out.println();
		System.out.println("Book 1 :"+b1);
		System.out.println("Book 2 :"+b2);
		sc.close();
		
	}
}


//b1.setPrice(b2.getPrice());
//System.out.println();
//System.out.println("After copy");
//System.out.println(b1);
//System.out.println(b2);

/*
 *  Description:

Create a Book class (Business Logic Class) that represents a book in a library.

Non-static Fields:
Field Name	Data Type	Access Modifier
bookId	      int	              private
bookTitle	 String	      private
bookPrice	 double	      private
Constructors:

Parameterized constructor to initialize all fields.

Copy constructor (Deep Copy) that creates a new independent object with the same data.

Methods:

Getters and Setters for all fields.

Method:

public double getDiscountedPrice()


Condition:

If bookPrice >= 1000 → 20% discount

If bookPrice >= 500 && bookPrice < 1000 → 10% discount

Else → no discount

toString() method to display full book details with discounted price.

Execution Class (BookDemo):

Take user input for a book.

Create a deep copy using copy constructor.

Modify the copied object’s price.

Print both — show that the original book’s details do not change.

✅ Expected Output:
Enter Book ID : 101
Enter Book Title : Java Programming
Enter Book Price : 950

Before modifying:
Book 1 Details : ID = 101, Title = Java Programming, Price = 950.0, Discounted Price = 855.0
Book 2 Details : ID = 101, Title = Java Programming, Price = 950.0, Discounted Price = 855.0

After modifying Book 2 price:
Book 1 Details : ID = 101, Title = Java Programming, Price = 950.0, Discounted Price = 855.0
Book 2 Details : ID = 101, Title = Java Programming, Price = 1200.0, Discou
 */



