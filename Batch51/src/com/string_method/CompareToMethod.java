package com.string_method;

public class CompareToMethod
{
	public static void main(String[] args) 
	{
		String s1 = "Sachin";
		String s2 = "Sachin";
		String s3 = "Ratan";
		
		System.out.println(s1.compareTo(s2));
		System.out.println(s1.compareTo(s3));
		System.out.println(s3.compareTo(s1));
		
		System.out.println("--------------------");
		
		String s4 = "Apple";
		String s5 = "apple";
		System.out.println(s4.compareTo(s5));
		System.out.println(s5.compareTo(s4));
		System.out.println("--------------------");
		
		String s6 = "Ravii";
		String s7 = "Rajeev";
		
		System.out.println("--------------------");
		System.out.println(s6.compareTo(s7));
	}
}
