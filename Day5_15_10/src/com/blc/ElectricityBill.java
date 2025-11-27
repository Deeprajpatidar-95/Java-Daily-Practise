package com.blc;

public class ElectricityBill 
{
	private int id;
	private String name;
	private double units;
	
	
	public void setConsumerData(int id , String name, double units)
	{
		this.id = id;
		this.name = name;
		this.units = units;
	}
	
	public void calculateBillAmount()
	{
		double total,dis=0.0, f=0.0;
		
		if(units<=100)
		{
			 total = units*5;
			 f = dis+total;
		}
		else if(units>101 && units<=300)
		{
			total = units*7;
			f = dis+total;
		}
		else
		{
			total = units*10;
			f = dis+total;
		}
		
		if(total>2000)
		{
			dis = total*5/100;
			f = dis+total;
		}
		
		System.out.println("Total Bill Amount :"+total);
		System.out.println("Surcharge Amount :"+dis);
		System.out.println("Final bill after Surcharge :"+f);
	}
	
	public String toString() {
		return "ElectricityBill [id=" + id + ", name=" + name + ", units=" + units + "]";
	}
}
