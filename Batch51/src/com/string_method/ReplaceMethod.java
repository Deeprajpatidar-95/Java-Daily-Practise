package com.string_method;

public class ReplaceMethod
{
	public static void main(String[] args) 
	{
		String s1 = "abababab";
		System.out.println("Before replacement :"+s1);
		
		s1 = s1.replace('b', 'B');
		System.out.println("After replacement :"+s1);
		
		System.out.println("-----------------");
		
		String s2 = "Manager";
		s2 = s2.replace("Man", "Dam");
		System.out.println(s2);
	}
}
