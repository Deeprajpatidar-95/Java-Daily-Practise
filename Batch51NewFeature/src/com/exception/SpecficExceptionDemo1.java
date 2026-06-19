package com.exception;

public class SpecficExceptionDemo1 
{
	public static void main(String[] args) 
	{
		try
		{
			String str = null;
			IO.println(str.length());
		} 
		catch (NullPointerException  e) 
		{
			e.printStackTrace();
			IO.println("..............................");
			
			IO.println(e.getMessage());
		}
	}
}
