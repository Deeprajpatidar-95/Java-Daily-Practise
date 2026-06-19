package com.nested_class;

class Outer1 
{
	static int x = 7;
	
	static class Inner
	{
		static void msg()
		{
			IO.println("x value is :"+x);
		}
	}
}

public class Test3 
{
	public static void main(String[] args) 
	{
		Outer1.Inner.msg();
	}
}
