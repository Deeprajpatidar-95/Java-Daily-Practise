package com.instanceof_operator;

class Vehicle
{
}
class BMW extends Vehicle
{
}
class Audi extends Vehicle
{
}
class Naxon extends Vehicle
{
}

public class InstanceOfDemo4 
{
	public static void main(String[] args) 
	{
//		BMW b = new  BMW();
//		acceptCarType(b);
		
		System.out.println("----------------------------------");
		
		Audi a = new Audi();
		acceptCarType(a);
		
	}
	public static void acceptCarType(Vehicle v)
	{
		if(v instanceof BMW)
		{
			System.out.println("BMW Car");
		}
		else
		{
			System.out.println("Audi Car");
		}
	}
}
