package com.factory_method;

public class LaptopFactory 
{
	private String name;
	private int modelYear;
	private double price;
	private int custAge;
	
	
	private LaptopFactory(String name, int modelYear, double price, int custAge)
	{
		this.name = name;
		this.modelYear = modelYear;
		this.price = price;
		this.custAge = custAge;
	}
	
	public static LaptopFactory getLaptopObject(String name, int modelYear, double price, int custAge)
	{
		return new LaptopFactory(name, modelYear, price, custAge);
	}
	
	public double calculatePremium(double price)
	{
		if(modelYear<2018)
		{
			return price = price+(price*15/100);
		}
		
		if(custAge<25)
		{
			return price = price+(price*10/100);
		}
		else if(custAge>=25  && custAge<=40)
		{
			return price = price+(price*5/100);
		}
		else
		{
			return price = price+(price*3/100);
		}
	}
	
	public void display()
	{
		System.out.println();
		System.out.println("Laptop Details :");
		System.out.println("Leptop Brand :"+name);
		System.out.println("Leptop Model Year :"+modelYear);
		System.out.println("Leptop Price :"+price);
		System.out.println("Custumer Age :"+custAge);
	}
}
