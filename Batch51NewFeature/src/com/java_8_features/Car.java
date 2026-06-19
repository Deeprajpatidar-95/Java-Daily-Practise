package com.java_8_features;

public class Car implements Vehicle
{
	@Override
	public void run()
	{
		IO.println("Car is running....");
	}
	
	@Override
	public void horn()
	{
		IO.println("Car is having horn facility...");
	}
	
	public void digitalMeter()
	{
		IO.println("Car is having digital meter facilty...");
	}
}
