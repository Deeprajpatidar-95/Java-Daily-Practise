package com.inner_demo;

class OuterClass
{
	private int x = 200;
	
	class InnerClass
	{
		public void display()
		{
			IO.println("Inner class display method..");
		}
		
		public void getValue()
		{
			display();
			IO.println("Can access outer private value :"+x);
		}
	}
	
	//Outer display method
	public void display()
	{
		IO.println("Outer display method..");
	}
}

public class Test9 
{
	public static void main(String[] args) 
	{
		OuterClass out = new OuterClass();
		
		OuterClass.InnerClass in = out . new InnerClass();
		
		in.getValue();
		out.display();
	}
}













