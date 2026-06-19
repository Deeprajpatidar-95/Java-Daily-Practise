package com.exception;

public class ExceptionPropagationUsingUnchecked1
{
	void main()
	{
		IO.println("Main method started!!!!");
		m1();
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
