package com.blc;

public class Product
{
	private int id;
	private String name;
	private double price;
	
	
	public void setProductDetails(int id, String name, double price)
	{
		this.id = id;
		this.name = name;
		this.price = price;		
	}
	
	public void calculateDiscount()
	{
		double inc = 0;
		if(price<1000)
		{
			inc = price*5/100;
			price= price-inc;
		}
		else if(price>=1000 && price<=5000)
		{
			inc = price*10/100;
			price= price-inc;
		}
		else
		{
			inc = price*15/100;
			price= price-inc;
		}
		System.out.println("Discount amount :"+inc);
		System.out.println("Price after Discount :"+price);
	}
	
	public String toString() {
		return "Product [id=" + id + ", name=" + name + ", price=" + price + "]";
	}
}