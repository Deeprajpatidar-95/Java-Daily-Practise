package com.static_block;

class Sample
{
	static 
	{
		System.out.println("Static block");
		x = m1();
		System.out.println("X from static block :"+Sample.x);
	}
	
	public static int m1()
	{
		System.out.println("Static method ");
		return 100;
	}
	static int x;
}

public class StaticBlockDemo11 
{

	public static void main(String[] args) 
	{
		System.out.println("X from main method :"+Sample.x);
	}

}
