package com.string_method;

public class EqualsIgonoreCaseMethod 
{
	public static void main(String[] args) 
	{
		String username = args[0];
		if(username.equalsIgnoreCase("nit"))
		{
			System.out.println("Welcome to NIT Institute");
		}
		else
		{
			System.out.println("Sorry! Wrong username/password");
		}
	}
}
