package com.inner_demo;

class Outer1
{
	private int x = 100;
	
	class Inner
	{
		int x = 200;
		
		public void show()
		{
			IO.println("Inner x value is :"+this.x);
			IO.println("Outer x value is :"+Outer1.this.x);
		}
	}
}

public class VariableShadow 
{
	public static void main(String[] args) 
	{
		Outer1.Inner in = new Outer1().new Inner();
		in.show();
	}
}
