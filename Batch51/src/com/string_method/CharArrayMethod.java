package com.string_method;

public class CharArrayMethod 
{
	public static void main(String[] args) 
	{
		String str = "Java technology";
		
		char characters[] = str.toCharArray();
		
		for(char ch : characters)
		{
			System.out.println(ch);
		}
		
		System.out.println("String length is :"+str.length());
		System.out.println("Char length is :"+characters.length);
	}
}
