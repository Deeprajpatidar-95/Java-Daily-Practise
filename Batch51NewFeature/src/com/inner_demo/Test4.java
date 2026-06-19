package com.inner_demo;

class MyOuter2
{
	static int x = 7;
	
	class Inner
	{
		public static void seeOuter()
		{
			IO.println("Outer x is :"+x);
		}
	}
}

public class Test4
{
	public static void main(String[] args) 
	{
		MyOuter2.Inner.seeOuter();
	}
}
