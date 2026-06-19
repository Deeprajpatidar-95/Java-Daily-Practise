package com.exception;

public class PassingExceptionErrorMessage 
{
	public static void main(String[] args) 
	{
		Exception e = new ArrayIndexOutOfBoundsException("Array is out of bound ");
		IO.println(e);
	}
}
