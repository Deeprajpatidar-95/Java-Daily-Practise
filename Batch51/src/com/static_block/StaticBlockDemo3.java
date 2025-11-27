package com.static_block;

class Foo1
{
	static int x;
	static 
	{
		System.out.println("x value is :"+x);
	}
}

public class StaticBlockDemo3 
{
	public static void main(String[] args) 
	{
		new Foo1();
	}
}
