package com.co_variant;

class Alpha
{
	
}
class Beta extends Alpha
{
	
}

class Vehicle
{
	public Alpha run()
	{
		System.out.println("Generic vehicle is Running");
		return null;
	}
}
class Car extends Vehicle
{
	@Override
	public Beta run()
	{
		System.out.println("Car vehicle is running");
		return null;
	}
}
public class CoVariantDemo2 
{
	public static void main(String[] args) 
	{
		Vehicle v = new Car();
		v.run();
	}
}









