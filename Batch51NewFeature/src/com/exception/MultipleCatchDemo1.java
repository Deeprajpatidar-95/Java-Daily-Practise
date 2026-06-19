package com.exception;

public class MultipleCatchDemo1 
{
	void main()
	{
		IO.println("Main Method Started!!!");
		try
		{
			int x = 10/2;
			IO.println(x);
			
			int arr[] = {10,20,30};
			IO.println(arr[2]);
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			IO.println("Array index is out of bound...");
		}
		catch(ArithmeticException e)
		{
			IO.println("Divide by zero problem...");
		}
		catch(Exception e)
		{
			IO.println("No Abnormal termination...");
		}
		IO.println("Main Method ended...");
	}
}
