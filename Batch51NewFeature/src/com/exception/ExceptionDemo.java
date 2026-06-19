package com.exception;

class Foo
{
	
}

public class ExceptionDemo
{
	public static void main(String[] args) 
	{
		try
		{
			//throw new Foo  //error Foo can not be converted to exception...
		}
		catch(Exception e)
		{
			IO.println(e);
		}
	}
}
