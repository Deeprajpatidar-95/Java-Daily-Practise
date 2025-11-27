package com.deep_copy;

public class Product 
{
	private double price;
	
	public Product()
	{
		
	}
	
	public Product(double price)
	{
		this.price = price;
	}
	
	public void setPrice(double price)
	{
		this.price = price;
	}
	
	public double getPrice()
	{
		return price;
	}

	@Override
	public String toString() 
	{
		return "Product [price=" + price + "]";
	}
	
	
}
