package com.exception;

public class TryDemo2 
{
	public static void main(String[] args) 
	{
		IO.println("Main method started");
		try 
		{
			//IO.println(10/0);
			   // (OR)
			throw new ArithmeticException("My error message for division of zero");
		} 
		catch (Exception e)
		{		
			IO.println(e);
		}
		IO.println("Main method ended");
	}
}
