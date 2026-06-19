package com.try_with_resources;

import java.util.InputMismatchException;
import java.util.Scanner;

public class LimitationOfFinally 
{
	void main()
	{
		Scanner sc = null;
		
		try
		{
			sc = new Scanner(System.in);
			IO.println("Enter Your Salary ");
			double sal = sc.nextDouble();
			IO.println("Your salary is :"+sal);
		}
		catch(InputMismatchException e)
		{
			IO.println("Input is not in a proper format....");
		}
		
		finally
		{
			IO.println("Finally block...");
			sc.close();
		}
	}
}
