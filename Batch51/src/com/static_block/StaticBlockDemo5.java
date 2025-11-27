package com.static_block;

class A 
{
	static 
	{
		System.out.println("A"); //1
	}
	{
		System.out.println("B"); //3
	}
	A()
	{
		System.out.println("C"); //4
	}
}

class B extends A
{
	static
	{
		System.out.println("D"); //2
	}
	{
		System.out.println("E"); //5
	}
	B()
	{
		System.out.println("F");//6
	}
}

public class StaticBlockDemo5 
{
	public static void main(String[] args) 
	{
		new B();
	}
}
