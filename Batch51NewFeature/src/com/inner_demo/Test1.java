package com.inner_demo;

class Outer
{
	private int a = 15;
	
	class Inner
	{
		public void displayValue()
		{
			IO.println("Value of a is : "+a);
		}
	}
}

public class Test1 
{
	public static void main(String[] args) 
	{
//		Outer out = new Outer();
//		Outer.Inner in = out . new Inner();
		
		Outer.Inner in = new Outer().new Inner();
		in.displayValue();
	}
}
