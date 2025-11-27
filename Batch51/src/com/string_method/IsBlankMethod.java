package com.string_method;

public class IsBlankMethod 
{
	public static void main(String[] args) 
	{
		String s1 = "";
		String s2 = "\n\t";
		String s3 = "\n\t";
		String s4 = "Hello";
		
		System.out.println(s1.isBlank());
		System.out.println(s2.isBlank());
		System.out.println(s3.isBlank());
		System.out.println(s4.isBlank());
	}
}
