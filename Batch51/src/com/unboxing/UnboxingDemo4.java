package com.unboxing;

public class UnboxingDemo4 
{
	public static void main(String[] args) 
	{
		Integer i = 127;
		Integer j = 127;
		System.out.println(i==j); //true
		
		System.out.println("-----------------");
		
		Integer x = 128;
		Integer y = 128;
		System.out.println(x==y); //false
		
		System.out.println("-----------------");
		
		Integer p = 130;
		Integer q = 130;
		System.out.println(p.equals(q)); //true
		
	}
}
