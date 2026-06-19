package com.exception;

public class TryDemo1
{
	public static void main(String[] args) 
	{
		try
		{
			int x = Integer.parseInt(IO.readln("Enter the value of x : "));
			int y = Integer.parseInt(IO.readln("Enter the value of y : "));
			
			int res = x/y;
			IO.println("Result is : "+res);
			IO.println("Try block end");
		}
		catch(Exception e)
		{
			IO.println("Inside catch block");
			IO.println(e);
		}
		IO.println("Main method completed");
	}
}
