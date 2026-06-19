package com.exception;

public class ExceptionPropagationUsingUnchecked2 
{
	void main()
	{
		IO.println("Main method started!!!!");
		try
		{
			m1();
		}
		catch(ArithmeticException e)
		{
			IO.println("Handled by main method..");
		}
		IO.println("Main method ended!!!!");
	}
	
	public static void m1()
	{
		IO.println("M1 method started!!!!!");
		m2();
		IO.println("M1 method ended!!!!!");
	}
	
	public static void m2()
	{
		IO.println("M2 method started!!!!!");
		
		int z = 10/0;
		
		IO.println("M2 method ended!!!!!");
	}
}
