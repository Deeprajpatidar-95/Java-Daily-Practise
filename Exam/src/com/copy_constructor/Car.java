package com.copy_constructor;

public class Car 
{
	private String model;
	private double price;
	private int power;
	
	public Car(String model, double price, int power)
	{
		this.model = model;
		this.price = price;
		this.power = power;
	}
	
	public Car(Car c)
	{
		this.model = c.model;
		this.price = c.price;
		this.power = c.power;
	}
	
	public void setPower(int power)
	{
		this.power = power;
	}
	
	public int getPower()
	{
		return power;
	}
	
	public void display()
	{
		System.out.println();
		System.out.println("Car Model :"+model);
		System.out.println("Car Price :"+price);
		System.out.println("Car Power :"+power);
	}
}
