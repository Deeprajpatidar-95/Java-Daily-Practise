package com.exception;

public class CustomerDemo 
{
	public static void main(String[] args) 
	{
		try
		{
			IO.println("Welcome client!, Welcome to this application");
			
			int x = Integer.parseInt(IO.readln("Enter your first number : "));
			int y = Integer.parseInt(IO.readln("Enter your second number : "));
			
			int res = x/y;
			IO.println("Result is : "+res);
		}
		catch(Exception e)
		{
			System.err.println("Don't put zero here");
		}
		IO.println("Thank you 4 visiting. Please visit again");
	}
}
