package com.blc;

public class Book 
{
	private String title;
	private String author;
	private double price;
	
	
	
	
	public Book(String title, String author, double price) 
	{
		super();
		this.title = title;
		this.author = author;
		this.price = price;
		
		if(price<=0)
		{
			System.err.println("Book price cannot be negative :");
			System.exit(0);
		}
	}
	
	
	public void applyDiscount(double discountPer)
	{
		if(price<500)
		{
			discountPer = price;
		}
		else if(price<1000 && price>500)
		{
			discountPer = price*10/100;
		}
		else if(price<3000)
		{
			discountPer = price*20/100;
		}
		else
		{
			discountPer = price*30/100;
		}
		System.out.println("Discount of book :"+discountPer);
	}


	
	public String toString() {
		return "Book [title=" + title + ", author=" + author + ", price=" + price + "]";
	}
	
	
	
	
}
