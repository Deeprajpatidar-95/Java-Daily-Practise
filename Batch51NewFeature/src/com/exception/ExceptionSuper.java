package com.exception;

public class ExceptionSuper 
{
	public static void main(String[] args) 
	{
		Exception e1 = new ArithmeticException();
		IO.println(e1);
		
		Exception e2 = new InterruptedException();
		IO.println(e2);
	}
}
