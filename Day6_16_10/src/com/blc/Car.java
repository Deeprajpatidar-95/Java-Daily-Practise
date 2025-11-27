package com.blc;

public class Car 
{
	private String model;
	private int year;
	private double price;
	
	
	
	
	public Car(String model, int year, double price) 
	{
		super();
		this.model = model;
		this.year = year;
		this.price = price;
		
		if(year<2010)
		{
			System.err.println("Year must be Greater Than 2010 :");
			System.exit(0);
		}
		
		if(price<=0)
		{
			System.err.println("Price must be postive Integer");
			System.exit(0);
		}
	}
	
	


	public String toString() 
	{
		return "Car [model=" + model + ", year=" + year + ", price=" + price + "]";
	}
	
	
	
}
