package com.java_8_features;

public class Bike implements Vehicle
{
	@Override
	public void run()
	{
		IO.println("Bike is running...");
	}
	
	@Override
	public void horn()
	{
		IO.println("Bike is having horn facility...");
	}
}
