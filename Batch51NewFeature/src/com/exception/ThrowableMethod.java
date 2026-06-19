package com.exception;

public class ThrowableMethod 
{
	public static void main(String[] args) 
	{
		try
		{
			int arr[] = new int [-10];
		}
		catch(Exception e)
		{
			IO.println("Array size must be positive Integer..");
			IO.println("...................................");
			
			IO.println(e.toString()); //FQN : errorMessage
			IO.println("....................................");
			
			IO.println(e.getMessage()); //errorMessage
			IO.println("....................................");
			
			e.printStackTrace();
		}
	}
}
