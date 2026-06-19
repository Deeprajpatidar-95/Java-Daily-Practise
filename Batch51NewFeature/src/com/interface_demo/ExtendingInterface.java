package com.interface_demo;

interface Alpha
{
	void m1();
}

interface Beta extends Alpha
{
	void m2();
}

class MyClass implements Beta
{
	@Override
	public void m1()
	{
		System.out.println("M1 method overridden...");
	}
	
	public void m2()
	{
		System.out.println("M2 method overridden...");
	}
}

public class ExtendingInterface 
{
	public static void main(String[] args) 
	{
		MyClass myclass = new MyClass();
		myclass.m1();
		myclass.m2();
	}
}
