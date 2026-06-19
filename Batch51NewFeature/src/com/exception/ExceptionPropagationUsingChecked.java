package com.exception;

class Test
{
	static 
	{
		IO.println("Static block of Foo class...");
	}
}

public class ExceptionPropagationUsingChecked 
{
	void main()
	{
		IO.println("Main method started!!!!");
		try
		{
			m1();
		}
		catch(ClassNotFoundException e)
		{
			IO.println("Handled by main method..");
		}
		IO.println("Main method ended!!!!");
	}
	
	public static void m1() throws ClassNotFoundException
	{
		IO.println("M1 method started!!!!!");
		m2();
		IO.println("M1 method ended!!!!!");
	}
	
	public static void m2() throws ClassNotFoundException
	{
		IO.println("M2 method started!!!");
		
		Class.forName("com.exception.Test1");
		
		IO.println("M2 method ended!!!");
	}
}
