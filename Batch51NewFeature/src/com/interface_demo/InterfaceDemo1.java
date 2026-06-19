package com.interface_demo;

interface Vehicle
{
    void run();
}

public class InterfaceDemo1 
{
	public static void main(String[] args) 
	{
		Vehicle car = new Vehicle()
		{
			@Override
			public void run()
			{
				System.out.println("Car is running...");
			}
		};
		car.run();
		
		Vehicle bike = new Vehicle()
		{
			@Override
			public void run()
			{
				System.out.println("Bike is running...");
			}
		};
		bike.run();
	}
}
