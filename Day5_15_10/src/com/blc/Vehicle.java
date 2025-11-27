package com.blc;

public class Vehicle 
{
	private int id;
	private String name;
	private double price;
	
	public void setVechicleData(int id, String name, double price)
	{
		this.id = id;
		this.name = name;
		this.price = price;
	}
	
	public void calculateTax()
	{
		double gst;
		if(price<50000)
		{
			gst = price*8/100;
			price = price+gst;
		}
		else if(price>=50000 && price<100000)
		{
			gst = price*12/100;
			price = price+gst;
		}
		else 
		{
			gst = price*18/100;
			price = price+gst;
		}
		System.out.println("Tax Amount  :"+gst);
		System.out.println("Price after Tax :"+price);
	}
	
	public String toString() {
		return "Vehicle [id=" + id + ", name=" + name + ", price=" + price + "]";
	}
}
