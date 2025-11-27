package com.string_method;

public class IndexOfMethod 
{
	public static void main(String[] args) 
	{
		String str = "India is my country and It is in asia";
		
		int index = str.indexOf("is");
		int index1 = str.lastIndexOf("is");
		System.out.println(index);
		System.out.println(index1);
	}
}
