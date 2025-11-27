package com.deep_copy;

public class Book 
{
	private int bookId;
	private String bookName;
	private double bookPrice;
	
	
	public Book()
	{
		
	}
	
	public Book(int bookId, String bookName, double bookPrice)
	{
		this.bookId = bookId;
		this.bookName = bookName;
		this.bookPrice = bookPrice;
	}
	
	public void setId(int bookId)
	{
		this.bookId = bookId;
	}
	
	public int getId()
	{
		return bookId;
	}
	
	public void setName(String bookName)
	{
		this.bookName = bookName;
	}
	
	public String getName()
	{
		return bookName;
	}
	
	public void setPrice(double bookPrice)
	{
		this.bookPrice = bookPrice;
	}
	
	public double getPrice()
	{
		return bookPrice;
	}
	
	public double getDiscountedPrice()
	{
		if(bookPrice>=1000)
		{
			return bookPrice-(bookPrice*20/100);
		}
		else if(bookPrice>=500 && bookPrice<1000)
		{
			return bookPrice-(bookPrice*10/100);
		}
		else
		{
			return bookPrice;
		}
	}

	@Override
	public String toString() 
	{
		return "Book [bookId=" + bookId + ", bookName=" + bookName + ", bookPrice=" + bookPrice + ", Discount Price = "+getDiscountedPrice()+"]";
	}
	
	
}
