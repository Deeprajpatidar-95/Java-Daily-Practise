package com.constructor_chaining;

class Alpha
{
	public Alpha()
	{
		System.out.println("No Argument constructor of Alpha class :");
	}
	
	public Alpha(int x)
	{
		this();
		System.out.println("Parameterized constructor of alpha class :"+x);
	}
}

class Beta extends Alpha
{
	public Beta()
	{
		super(10);
		System.out.println("No Argument constructor of Beta class :");
	}
}

public class ConstructorChainingDemo4 
{
	public static void main(String[] args) 
	{
		//Beta beta = new Beta();
	}
}
