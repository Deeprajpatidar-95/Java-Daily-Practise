package com.autoboxing;

public class AutoboxingDemo4 
{
	public static void main(String[] args)
	{
		Integer a = Integer.valueOf(15);
		Integer b = Integer.valueOf("25");
		
		Integer c = Integer.valueOf("111", 36); //base is 36  
		
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);
				
	}
}
