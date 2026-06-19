package com.try_with_resources;

import java.util.InputMismatchException;
import java.util.Scanner;

public class TryWithResourcesDemo2 
{
	void main() throws Exception
	{
		Scanner sc = new Scanner(System.in);
		try(sc)
		{
			IO.print("Enter your id : ");
			int id = sc.nextInt();
			IO.println("Your ID is : "+id);
		}
		catch(InputMismatchException e)
		{
			IO.println("Invalid Input..");
		}
	}
}
