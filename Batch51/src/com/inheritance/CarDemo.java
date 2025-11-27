package com.inheritance;

class Vehicle
{
	protected int noOfEngine =1;
	
	public void startVehcile()
	{
		System.out.println("Vehcle started :");
	}
}

class Car extends Vehicle
{
	protected String engineType = "Battery";
	
	public void carInfo()
	{
		System.out.println("Number Of Engine :"+this.noOfEngine);
		System.out.println("Engine Type is :"+this.engineType);
	}
}

public class CarDemo 
{
	public static void main(String[] args) 
	{
		Car c1 = new Car();
		c1.carInfo();	
	}
}
