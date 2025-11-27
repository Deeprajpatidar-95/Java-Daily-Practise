package com.constructor_overloading;

public class Addition 
{
	public Addition(int x, int y)
	{
		super();
		System.out.println("The sum of Integer is :"+(x+y));
	}
	
	public Addition(String x, String y)
	{
		this(12, 20);
		System.out.println("Concetnation of Two String :"+(x+y));
	}
	
	public Addition(double x , double y)
	{
//		this("Batch", " 51");
		System.out.println("The sum double is :"+(x+y));
	}
	
	public String toString()
	{ 
		return "The execution completed";
	}
}


