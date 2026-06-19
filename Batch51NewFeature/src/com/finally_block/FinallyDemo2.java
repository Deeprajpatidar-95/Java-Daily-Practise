package com.finally_block;

public class FinallyDemo2 
{
	void main()
	{
		try
		{
			int arr[] = new int[-9];
		}
		catch(NegativeArraySizeException e)
		{
			IO.println("Array size must be positive......");
		}
		finally
		{
			IO.println("Finally Block...");
		}
		IO.println("Terminated normally...");
	}
}
