package com.string_method;

public class ContainsMethod 
{
	public static void main(String[] args) 
	{
		String str = "Java is a platform independent language";
		
		boolean isAvailable = str.contains("independent");
		System.out.println("Is Available :"+isAvailable);
		
		System.out.println("-------------------------");
		
		isAvailable = str.contains("Python");
		System.out.println("Is available :"+isAvailable);
	}
}
