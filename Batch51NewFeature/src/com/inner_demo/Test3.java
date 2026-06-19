package com.inner_demo;

class MyOuter1
{
	private int x = 15;
	
	class MyInner
	{
		public void seeOuter()
		{
			IO.println("Outer x is :"+x);
		}
	}
}

public class Test3 
{
	public static void main(String[] args) 
	{
		MyOuter1.MyInner m = new MyOuter1().new MyInner();
		m.seeOuter();
	}
}
