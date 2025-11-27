package com.unboxing;

public class UnboxingDemo2 
{
	public static void main(String[] args) 
	{
		Integer i = 15;
		
		System.out.println(i.byteValue());
		System.out.println(i.shortValue());
		System.out.println(i.intValue());
		System.out.println(i.longValue());
		System.out.println(i.floatValue());
		System.out.println(i.doubleValue());
		
		System.out.println("--------------------");
		
		Character c1 = 'A';
		char ch = c1.charValue();
		System.out.println(ch);
		
		System.out.println("---------------------");
		
		Boolean b1 = true;
		boolean b = b1.booleanValue();
		System.out.println(b);
	}
}
