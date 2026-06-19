package com.exception;

import java.util.InputMismatchException;
import java.util.Scanner;

public class MultipleTryCatch 
{
	void main()
	{
		try
		{
			String str = "Java";
			Integer val  = Integer.valueOf(str);
			IO.println(val);
		}
		catch(NumberFormatException e)
		{
			IO.println("Number is not in a Proper format...");
		}
		try
		{
			Object obj[] = new Integer[3];
			obj[0] = 100;
			obj[1] = 200;
			obj[2] = true;
		}
		catch(ArrayStoreException e)
		{
			IO.println("Inserting Illegal data in the array...");
		}
		try
		{
			Scanner sc = new Scanner(System.in);
			IO.println("Enter your age : ");
			int age = sc.nextInt();
			IO.println("Your age is : "+age);
			sc.close();
		}
		catch(InputMismatchException e)
		{
			IO.println("Input data is not in a proper format...");
		}
	}
	
}
