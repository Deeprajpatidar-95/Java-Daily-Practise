package com.inner_demo;

class MyOuter
{
	private int x = 7;
	
	public void makeInner()
	{
		Inner in = new Inner();
		IO.println("Inner y is :"+in.y);
		in.setOuter();
	}
	
	class Inner
	{
		private int y = 15;
		
		public void setOuter()
		{
			IO.println("Outer x is : "+x);
		}
	}
}

public class Test2
{
	public static void main(String[] args) 
	{
		MyOuter m = new MyOuter();
		m.makeInner();
	}
}
