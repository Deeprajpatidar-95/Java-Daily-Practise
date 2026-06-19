package com.nested_class;

class Outer2
{
	int x = 15;
	
	static class Inner
	{
		void msg()
		{
			Outer2 out = new Outer2();
			IO.println("x value is :"+out.x);
		}
	}
}

public class Test4 
{
	public static void main(String[] args) 
	{
		Outer2.Inner obj = new Outer2.Inner();
		obj.msg();
	}
}