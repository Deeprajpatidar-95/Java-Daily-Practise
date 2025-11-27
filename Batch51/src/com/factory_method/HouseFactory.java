package com.factory_method;

public class HouseFactory 
{
	private int bookId;
	private String bookTitle;
	private double bookPrice;
	
	private HouseFactory(int bookId, String bookTitle, double bookPrice)
	{
		this.bookId = bookId;
		this.bookPrice = bookPrice;
		this.bookTitle = bookTitle;
	}
	
	public static HouseFactory getBookObject(int bookId, String bookTitle, double bookPrice)
	{
		if(bookPrice<=0)
		{
			System.out.println("Invalid Price");
			System.exit(0);
		}
		return new HouseFactory(bookId, bookTitle, bookPrice);
	}
	
	public double getDiscountedPrice()
	{
		double total = 0.0;
		if(bookPrice>1000)
		{
			total = bookPrice-(bookPrice*20/100);
			return total;
		}
		else
		{
			total = bookPrice-(bookPrice*10/100);
			return total;
		}
	}
	
	public void displayData()
	{
		System.out.println("Book Details :");
		System.out.println("Book ID :"+bookId);
		System.out.println("Book Title :"+bookTitle);
		System.out.println("Book Price :"+bookPrice);
	}
}
