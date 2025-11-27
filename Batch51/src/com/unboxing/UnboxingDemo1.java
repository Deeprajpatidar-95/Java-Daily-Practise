package com.unboxing;

public class UnboxingDemo1 
{
	public static void main(String[] args) 
	{
		Integer obj = 15; //upto jdk 1.4v
		int x = obj.intValue();
		System.out.println(x);		
		
		System.out.println("-------------------------");
		
		Integer y = 25;
		int z = y;
		System.out.println(z);
	}
}
