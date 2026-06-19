package com.exception;

public class SpecficExceptionDemo2 
{
	public static void main(String[] args) 
	{
		try
		{
			throw new OutOfMemoryError();
		}
		catch(Error e)
		{
			IO.println("Handle by Catch Block");
		}
	}
}
