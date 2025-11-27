package com.non_static_block;

class Demo
{
	public Demo()
	{
		this(10);
		System.out.println("No argument Construtor");
	}
	
	public Demo(int x)
	{
		System.out.println("Parameterized construtor");
	}
	
	{
		System.out.println("Non Static Field");
	}
}

public class NonStaticBlockDemo2
{
	public static void main(String[] args) 
	{
		Demo d1 = new Demo();
	}
}
