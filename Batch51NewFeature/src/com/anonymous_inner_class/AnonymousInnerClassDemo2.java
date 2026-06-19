package com.anonymous_inner_class;

abstract class Vehicle
{
	public abstract void run();
}

public class AnonymousInnerClassDemo2
{
	public static void main(String[] args) 
	{
//		anonymous Inner class
		Vehicle car = new Vehicle()
		{
			public void run()
			{
				IO.println("Car is running...");
			}
		};
		car.run();
//	    anonymous Inner class
		Vehicle bike = new Vehicle()
		{
			public void run()
			{
				IO.println("Bike is running...");
			}
		};
		bike.run();
		
		//Anonymous inner class without reference
		new Vehicle()
		{
			@Override
			public void run()
			{
				IO.println("Bus is running...");
			}
		}.run();;
	}
}
