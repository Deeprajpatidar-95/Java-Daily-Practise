package com.static_block;

class Demo
{
	final static int a;
	
	static
	{
		m1();
		a=100;
		System.out.println("User value is :"+a);
	}
	
	public static void m1()
	{
		System.out.println("Default value is :"+a);
	}
}

public class StaticBlockDemo4 
{
	 public static void main(String[] args) 
	 {
		 System.out.println("a value is :"+Demo.a);
	}
}
