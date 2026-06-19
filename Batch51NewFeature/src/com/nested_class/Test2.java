package com.nested_class;

class Outer
{
	static int x = 15;
	
	static class Inner
	{
		void msg()
		{
			IO.println("x value is :"+x);
		}
	}
}

public class Test2 
{
	public static void main(String[] args) 
	{
		Outer.Inner obj = new Outer.Inner();
		obj.msg();
	}
}
